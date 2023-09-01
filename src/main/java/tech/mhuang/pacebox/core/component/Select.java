package tech.mhuang.pacebox.core.component;

import java.io.Serializable;

/**
 * 选择框
 *
 * @param <Id> id
 * @author mhuang
 * @since 1.1.10
 */
public class Select<Id> implements Serializable {

    private Id id;

    private String name;

    private Boolean selected;

    public Id getId() {
        return id;
    }

    public void setId(Id id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean getSelected() {
        return selected;
    }

    public void setSelected(Boolean selected) {
        this.selected = selected;
    }
}
