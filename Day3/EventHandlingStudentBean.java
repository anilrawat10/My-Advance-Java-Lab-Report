
package Day3;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeSupport;

public class EventHandlingStudentBean {

    private String name;
    private PropertyChangeSupport support;

    public EventHandlingStudentBean() {
        name = "Mahesh";
        support = new PropertyChangeSupport(this);
    }

    public String getName() {
        return name;
    }
    public void setName(String newName) {
        String oldName = this.name;
        this.name = newName;
        support.firePropertyChange("name", oldName, newName);
    }
}
