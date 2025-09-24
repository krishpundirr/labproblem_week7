// File: SmartCampus.java
class SmartDevice {
    protected String name;
    public SmartDevice(String name) { this.name = name; }
}

class SmartClassroom extends SmartDevice {
    public SmartClassroom(String name) { super(name); }
    public void control() { System.out.println(name + " controls lighting, AC, and projectors."); }
}

class SmartLab extends SmartDevice {
    public SmartLab(String name) { super(name); }
    public void control() { System.out.println(name + " manages lab equipment and safety systems."); }
}

class SmartLibrary extends SmartDevice {
    public SmartLibrary(String name) { super(name); }
    public void control() { System.out.println(name + " tracks occupancy and book availability."); }
}

public class SmartCampus {
    public static void main(String[] args) {
        SmartDevice[] devices = {
            new SmartClassroom("Classroom A"),
            new SmartLab("Physics Lab"),
            new SmartLibrary("Central Library")
        };

        for (SmartDevice d : devices) {
            if (d instanceof SmartClassroom) {
                ((SmartClassroom) d).control();
            } else if (d instanceof SmartLab) {
                ((SmartLab) d).control();
            } else if (d instanceof SmartLibrary) {
                ((SmartLibrary) d).control();
            }
        }
    }
}