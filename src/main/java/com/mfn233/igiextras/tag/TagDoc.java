package com.mfn233.igiextras.tag;

import com.github.lunatrius.ingameinfo.tag.Tag;

/**
 * 只用来在 InGameInfoXML 的 tag 列表里显示的条目 —— 对应一个**元素**（Value），不是变量。
 *
 * <h2>为什么需要这个</h2>
 * {@code GuiTagList} 的构造里只遍历 {@code TagRegistry.getRegisteredTags()}，
 * 完全不碰 {@code ValueRegistry}（源码可查）。所以 {@code <hideif>} 这类元素
 * 想出现在 tag 列表里，只能以 {@code Tag} 的形态注册。
 *
 * <p>代价：它会真的变成 {@code <var>名字</var>} 可用的变量，求值返回空串。
 * 说明文字里会写明「元素，不是变量」，避免误导。
 */
public class TagDoc extends Tag {

    /** 显示用的说明键是 ingameinfoxml.tag.<名字>.desc，由 {@link Tag#getLocalizedDescription()} 拼出 */
    private final String category;

    public TagDoc(String category) {
        this.category = category;
    }

    @Override
    public String getCategory() {
        return this.category;
    }

    /** 不是真变量，求值为空 */
    @Override
    public String getValue() {
        return "";
    }
}
