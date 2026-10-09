package com.todd.finale.common.datagen;

import com.todd.finale.common.item.FOreItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import com.todd.finale.Finale;
import com.todd.finale.common.item.FItems;

public class FItemModelProvider extends ItemModelProvider {
    public FItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Finale.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(FOreItems.RAW_PERCUSSIONITE.get());
        basicItem(FItems.PERCUSSIONITE_INGOT.get());
        basicItem(FItems.ENDERSILT_BRICK.get());
    }
}
