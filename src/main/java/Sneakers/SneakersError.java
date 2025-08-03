package Sneakers;

public class SneakersError {
    private String SneakerID;
    private String Name;
    private String description;
    private String type;
    private String image;
    private float price;
    private Integer status;
    private String idError; // Biến để lưu lỗi ID

    // Constructor không tham số
    public SneakersError() {
        this.SneakerID = "";
        this.Name = "";
        this.description = "";
        this.type = "";
        this.image = "";
        this.price = 0;
        this.status = 0;
        this.idError = ""; // Khởi tạo mặc định
    }

    // Constructor đầy đủ tham số
    public SneakersError(String SneakerID, String Name, String description, String type, String image, float price, Integer status) {
        this.SneakerID = SneakerID;
        this.Name = Name;
        this.description = description;
        this.type = type;
        this.image = image;
        this.price = price;
        this.status = status;
        this.idError = ""; // Khởi tạo mặc định
    }

    // Getter và Setter
    public String getSneakerID() {
        return SneakerID;
    }

    public void setSneakerID(String SneakerID) {
        this.SneakerID = SneakerID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public String getIdError() {
        return idError;
    }

    public void setIdError(String idError) {
        this.idError = idError;
    }
}
