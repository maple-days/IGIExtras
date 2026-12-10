package com.mfn233.igiextras.value;

import com.github.lunatrius.ingameinfo.value.ValueComplex;
import com.github.lunatrius.ingameinfo.value.registry.ValueRegistry;

/**
 * {@code <hideif>} —— 条件为真时隐藏后面的内容，否则原样显示。
 *
 * <p>语法：**第一个子节点是布尔值，其余全是内容**
 * <pre>
 * &lt;hideif&gt;&lt;var&gt;inchat&lt;/var&gt;你正在聊天，这行会消失&lt;/hideif&gt;
 * &lt;hideif&gt;&lt;var&gt;sneaking&lt;/var&gt;潜行时看不到这行&lt;/hideif&gt;
 * &lt;hideif&gt;&lt;str&gt;true&lt;/str&gt;永远不显示&lt;/hideif&gt;
 * </pre>
 *
 * <p>条件求值后走 {@code Boolean.parseBoolean}（原版 {@code getBooleanValue(int)} 的实现），
 * 所以任何返回 {@code "true"} / {@code "false"} 的子节点都能用 —— 本附属提供的
 * {@code inchat} / {@code ingui} 变量，以及 InGameInfoXML 自带的 {@code sneaking}、
 * {@code sprinting}、{@code raining} 等等。
 *
 * <p>注意：条件必须是**能求值成布尔**的节点。写 {@code <str>inchat</str>} 不会生效
 * （字符串 "inchat" 解析为 false），要写 {@code <var>inchat</var>}。
 */
public class ValueHideIf extends ValueComplex {

    public static void register() {
        ValueRegistry.INSTANCE.register(new ValueHideIf().setName("hideif"));
    }

    /** 条件 + 至少一段内容 */
    @Override
    public boolean isValidSize() {
        return this.values.size() >= 2;
    }

    @Override
    public String getValue() {
        if (getBooleanValue(0)) {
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
