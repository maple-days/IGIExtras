package com.mfn233.igiextras.value;

import com.github.lunatrius.ingameinfo.value.ValueComplex;
import com.github.lunatrius.ingameinfo.value.registry.ValueRegistry;

/**
 * {@code <lengthof>} —— 输出内容的字符数。
 *
 * <p>语法：内容可以有多段
 * <pre>
 * &lt;lengthof&gt;&lt;var&gt;mainhandname&lt;/var&gt;&lt;/lengthof&gt;
 * </pre>
 *
 * <p>返回 Java 的 {@code String.length()}：中文 1 个字算 1，emoji 这类代理对算 2。
 *
 * <p>典型配合 {@link ValueTrim}：先量长度，再决定要不要截断，或者用
 * {@code <max>}/{@code <min>} 做判断。
 */
public class ValueLengthOf extends ValueComplex {

    public static void register() {
        ValueRegistry.INSTANCE.register(new ValueLengthOf().setName("lengthof"));
    }

    /** 至少一段内容 */
    @Override
    public boolean isValidSize() {
        return !this.values.isEmpty();
    }

    @Override
    public String getValue() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < this.values.size(); i++) {
            builder.append(getValue(i));
        }
        return Integer.toString(builder.length());
    }
}
