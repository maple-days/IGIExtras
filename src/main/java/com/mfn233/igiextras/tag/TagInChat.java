package com.mfn233.igiextras.tag;

import com.github.lunatrius.ingameinfo.tag.Tag;
import com.github.lunatrius.ingameinfo.tag.registry.TagRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiChat;

/**
 * {@code <var>inchat</var>} —— 聊天界面是否打开，返回 {@code "true"} / {@code "false"}。
 *
 * <p>判定与 InGameInfoXML 自己的 {@code handler.Ticker} 保持一致：{@code instanceof GuiChat}。
 *
 * <p>用途：
 * <pre>
 * &lt;hideif&gt;&lt;var&gt;inchat&lt;/var&gt;你正在聊天，这行会消失&lt;/hideif&gt;
 * </pre>
 *
 * <p>{@code getCategory()} 返回 {@code "extras"}，
 * 会把它们归到本附属自己的分类下（分类名由 lang 文件里的 ingameinfoxml.tag.category.extras.name 提供）。
 */
public class TagInChat extends Tag {

    public static void register() {
        TagRegistry.INSTANCE.register(new TagInChat().setName("inchat"));
    }

    @Override
    public String getCategory() {
        return "extras";
    }

    @Override
    public String getValue() {
        return Boolean.toString(Minecraft.getMinecraft().currentScreen instanceof GuiChat);
    }
}
