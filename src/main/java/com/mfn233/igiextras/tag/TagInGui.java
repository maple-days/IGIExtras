package com.mfn233.igiextras.tag;

import com.github.lunatrius.ingameinfo.tag.Tag;
import com.github.lunatrius.ingameinfo.tag.registry.TagRegistry;
import net.minecraft.client.Minecraft;

/**
 * {@code <var>ingui</var>} —— 是否打开了任意界面（背包、箱子、设置…），返回 {@code "true"} / {@code "false"}。
 *
 * <p>聊天界面也算「界面」，所以 {@code inchat} 成立时 {@code ingui} 一定成立。
 *
 * <p>用途：打开背包时把 HUD 收起来，避免和界面元素挤在一起。
 * <pre>
 * &lt;hideif&gt;&lt;var&gt;ingui&lt;/var&gt;[帧率] &lt;var&gt;fps&lt;/var&gt;&lt;/hideif&gt;
 * </pre>
 */
public class TagInGui extends Tag {

    public static void register() {
        TagRegistry.INSTANCE.register(new TagInGui().setName("ingui"));
    }

    @Override
    public String getCategory() {
        return "extras";
    }

    @Override
    public String getValue() {
        return Boolean.toString(Minecraft.getMinecraft().currentScreen != null);
    }
}
