package pharmatrack.models;

public class Facility {
    private String facilityId;
    private String name;
    private String type; // "WAREHOUSE", "PHARMACY", "HOSPITAL"
    private int storageCapacity;

    public Facility(String facilityId, String name, String type, int storageCapacity) {
        this.facilityId = facilityId;
        this.name = name;
        this.type = type;
        this.storageCapacity = storageCapacity;
    }

    public String getFacilityId() { return facilityId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getStorageCapacity() { return storageCapacity; }

    @Override
    public String toString() {
        return "Facility{" +
                "ID='" + facilityId + '\'' +
                ", Name='" + name + '\'' +
                ", Type='" + type + '\'' +
                ", Capacity=" + storageCapacity +
                '}';
    }
}
