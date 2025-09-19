package net.silverofgolden1.techworks.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.silverofgolden1.techworks.TechWorks;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab>  CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TechWorks.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TECHWORKS_TAB =  CREATIVE_MODE_TABS.register("techworks_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> ModItems.ALUMINUM_INGOT.get().getDefaultInstance())
                    .title(Component.translatable("creativetab.techworks_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModItems.ALUMINUM_INGOT.get());
                        // Add other items here as needed
                    })
                    .build());

    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
