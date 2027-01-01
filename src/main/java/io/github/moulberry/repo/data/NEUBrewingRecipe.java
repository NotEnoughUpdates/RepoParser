package io.github.moulberry.repo.data;

import lombok.Getter;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

@Getter
public class NEUBrewingRecipe implements NEURecipe {

    NEUIngredient base;
    NEUIngredient ingredient;
    NEUIngredient output;

    @Nullable
    String extraText;

    @Override
    public void fillItemInfo(NEUItem item) {
        if (extraText == null) {
            extraText = item.crafttext;
        }
    }

    @Override
    public Collection<NEUIngredient> getAllInputs() {
        ArrayList<NEUIngredient> inputs = new ArrayList<>(2);
        inputs.add(base);
        inputs.add(ingredient);
        return inputs;
    }

    @Override
    public Collection<NEUIngredient> getAllOutputs() {
        return Collections.singletonList(output);
    }
}
