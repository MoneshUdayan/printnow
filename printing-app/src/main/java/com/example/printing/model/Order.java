package com.example.printing.model;

import jakarta.persistence.*;

@Entity
@Table(name = "my_customersDetails")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

 

	

	private String paperSize;
    private String quality;
    private String filePath;
    private String address;
    private String phoneNo;
    private String Name;
    private String description;
    private String copies;
    private String color;
    private String layout;
    
    @Column(nullable = false)
    private String status = "Pending";

    





	@ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    // Constructors
    public Order() {}

    public Order(Long id, String paperSize, String quality, String filePath, String address, String phoneNo,
			String name, String description, String copies, String color, String layout, User user) {
		super();
		this.id = id;
		this.paperSize = paperSize;
		this.quality = quality;
		this.filePath = filePath;
		this.address = address;
		this.phoneNo = phoneNo;
		Name = name;
		this.description = description;
		this.copies = copies;
		this.color = color;
		this.layout = layout;
		this.user = user;
		this.status = "Pending";
	}

    
	// Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPaperSize() { return paperSize; }
    public void setPaperSize(String paperSize) { this.paperSize = paperSize; }

    public String getQuality() { return quality; }
    public void setQuality(String quality) { this.quality = quality; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}
	public String getDescription() {
		return description;
	}
	public String getCopies() {
		return copies;
	}



	public void setCopies(String copies) {
		this.copies = copies;
	}



	public String getColor() {
		return color;
	}
	public String getLayout() {
		return layout;
	}

	public void setLayout(String layout) {
		this.layout = layout;
	}

	public void setDescription(String description) {
		this.description = description;
	}



	public void setColor(String color) {
		this.color = color;
	}

	public String getStatus() { return status; }
	public void setStatus(String status) { this.status = status; }
}
