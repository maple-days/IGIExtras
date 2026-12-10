package com.mfn233.igiextras.value;

import com.github.lunatrius.ingameinfo.value.ValueComplex;
import com.github.lunatrius.ingameinfo.value.registry.ValueRegistry;

/**
 * {@code <showif>} —— 条件为真时显示后面的内容，否则隐藏。
 *
 * <p>与 {@link ValueHideIf} 正好相反：默认隐藏，条件成立才显示。
 *
 * <p>语法：**第一个子节点是布尔值，其余全是内容**
 * <pre>
 * &lt;showif&gt;&lt;var&gt;ingui&lt;/var&gt;[耐久] &lt;var&gt;mainhanddamageleft&lt;/var&gt;&lt;/showif&gt;
 * &lt;showif&gt;&lt;var&gt;inchat&lt;/var&gt;你正在聊天&lt;/showif&gt;
 * </pre>
 *
 * <p>条件求值走原版的 {@code getBooleanValue(int)}（即 {@code Boolean.parseBoolean}），
 * 所以任何返回 {@code "true"} / {@code "false"} 的子节点都能用。
 */
public class ValueShowIf extends ValueComplex {

    public static void register() {
        ValueRegistry.INSTANCE.register(new ValueShowIf().setName("showif"));
    }

    /** 条件 + 至少一段内容 */
    @Override
    public boolean isValidSize() {
        return this.values.size() >= 2;
    }

    @Override
    public String getValue() {
        if (!getBooleanValue(0)) {
            // 隐藏时不求值后面的子节点：图标类标签会在求值时登记 InfoItem，
            // 那样会出现「字没了但图标还在」
            return "";
        }

        StringBuilder builder = new StringBuilder();
        for (int i = 1; i < this.values.size(); i++) {
            builder.append(getValue(i));
        }
        return builder.toString();
    }
}
