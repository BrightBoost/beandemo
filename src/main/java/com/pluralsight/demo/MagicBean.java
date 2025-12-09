package com.pluralsight.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MagicBean extends Bean {
    private Spell spell;

    public MagicBean(@Value("${magicbean.recipe}") String recipe, Spell spell) {
        super(recipe);
        this.spell = spell;
    }

    public Spell getSpell() {
        return spell;
    }

    public void setSpell(Spell spell) {
        this.spell = spell;
    }
}
