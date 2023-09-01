package tech.mhuang.pacebox.core.component;

import java.io.Serializable;

/**
 * 复选
 *
 * @param <Id> id
 * @author mhuang
 * @since 1.1.10
 */
public class Checkbox<Id> implements Serializable {

    private Id id;

    private String name;

    private Boolean checked;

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

    public boolean getChecked() {
        return checked;
    }

    public void setChecked(Boolean checked) {
        this.checked = checked;
    }
}
