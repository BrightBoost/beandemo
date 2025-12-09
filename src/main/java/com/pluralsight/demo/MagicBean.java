package com.pluralsight.demo;

import org.springframework.stereotype.Component;

@Component
public class MagicBean {
    private Spell spell;

    public MagicBean(Spell spell) {
        this.spell = spell;
    }

    public Spell getSpell() {
        return spell;
    }

    public void setSpell(Spell spell) {
        this.spell = spell;
    }
}
