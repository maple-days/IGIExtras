package com.mfn233.igiextras.value;

import com.github.lunatrius.ingameinfo.value.ValueComplex;
import com.github.lunatrius.ingameinfo.value.registry.ValueRegistry;

/**
 * {@code <trim>} —— 把内容截断到指定字符数。
 *
 * <p>语法：**第一个子节点是长度，其余全是内容**
 * <pre>
 * &lt;trim&gt;&lt;num&gt;6&lt;/num&gt;{mainhandname}&lt;/trim&gt;
 * </pre>
 *
 * <p>规则：
 * <ul>
 *   <li>只保留前 N 个字符，**不追加省略号**（需要的话自己在内容里补）</li>
 *   <li>N 小于 0 → 按 0 处理（空串）</li>
 *   <li>内容本来就短 → 原样返回</li>
 *   <li>长度按 Java 的 char 计（中文 1 个，emoji 这类代理对算 2 个）</li>
 * </ul>
 *
 * <p>典型用途：物品名、群系名、拔刀剑中文名太长时截断，避免把 HUD 撑开。
 */
public class ValueTrim extends ValueComplex {

    public static void register() {
        ValueRegistry.INSTANCE.register(new ValueTrim().setName("trim"));
    }

    /** 长度 + 至少一段内容 */
    @Override
    public boolean isValidSize() {
        return this.values.size() >= 2;
    }

    @Override
    public String getValue() {
        int limit = getLimit();

        StringBuilder builder = new StringBuilder();
        for (int i = 1; i < this.values.size(); i++) {
            builder.append(getValue(i));
        }

        String content = builder.toString();
        return content.length() <= limit ? content : content.substring(0, limit);
    }

    /** 长度参数写错时按 0 处理，而不是让异常冒到渲染循环里 */
    private int getLimit() {
        try {
            return Math.max(0, getIntValue(0));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
