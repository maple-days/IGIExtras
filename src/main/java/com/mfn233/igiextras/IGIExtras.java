package com.mfn233.igiextras;

import com.github.lunatrius.ingameinfo.tag.registry.TagRegistry;
import com.mfn233.igiextras.tag.TagDoc;
import com.mfn233.igiextras.tag.TagInChat;
import com.mfn233.igiextras.tag.TagInGui;
import com.mfn233.igiextras.value.ValueHideIf;
import com.mfn233.igiextras.value.ValueLengthOf;
import com.mfn233.igiextras.value.ValueShowIf;
import com.mfn233.igiextras.value.ValueTrim;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * InGameInfoXML Extras —— 给 InGameInfoXML 增加自定义标签的小附属。
 *
 * <h2>为什么是 required-before</h2>
 * InGameInfoXML 的 {@code ClientProxy.preInit} 里，顺序是：
 * <pre>
 * ValueRegistry.INSTANCE.init();   // 注册内置标签
 * core.reloadConfig();             // 立刻解析 XML
 * </pre>
 * 所以自定义**元素**必须在它的 preInit **之前**进注册表，否则解析时就找不到。
 * {@code required-before:ingameinfoxml} 保证我们的 preInit 先跑。
 * （注意它的 modid 是 {@code ingameinfoxml}，不是 {@code ingameinfo} —— 按名字猜会直接
 * MissingModsException 崩掉，已踩过。）
 *
 * <p>变量（Tag）不受这个限制：它们在求值时才查表，迟到注册也没问题；
 * 但为了统一，这里也在 preInit 一起注册。
 *
 * <p>本 mod 仅客户端（InGameInfoXML 本身也是），服务端会直接跳过。
 */
@Mod(modid = Tags.MOD_ID, name = Tags.MOD_NAME, version = Tags.VERSION,
        dependencies = "required-before:ingameinfoxml",
        clientSideOnly = true,
        acceptableRemoteVersions = "*")
public class IGIExtras {

    public static final Logger LOGGER = LogManager.getLogger(Tags.MOD_NAME);

    private static final String CATEGORY = "extras";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // 元素：<hideif> <showif> <trim> <lengthof>
        ValueHideIf.register();
        ValueShowIf.register();
        ValueTrim.register();
        ValueLengthOf.register();

        // 变量：<var>inchat</var> <var>ingui</var>
        TagInChat.register();
        TagInGui.register();

        // 列表条目：元素本身不是变量，用只显示不求值的 Tag 让它们出现在 tag 列表里
        registerDoc("hideif");
        registerDoc("showif");
        registerDoc("lengthof");
        registerDoc("trim");

        LOGGER.info("registered elements <hideif> <showif> <trim> <lengthof> and variables inchat/ingui");
    }

    /** 注册一个只用于 tag 列表展示的条目（对应一个元素，不是真变量） */
    private static void registerDoc(String name) {
        TagRegistry.INSTANCE.register(new TagDoc(CATEGORY).setName(name));
    }
}
