package Hibernate5.FifthHibernateExample;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="newstudent")
public class NewStudent {
	
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
int id;
@Column
String name;
@Column
String city;

@Column
int pincode;

public NewStudent(int id, String name, String city, int pincode) {
	super();
	this.id = id;
	this.name = name;
	this.city = city;
	this.pincode = pincode;
}

public NewStudent(String name, String city, int pincode) {
	super();
	this.name = name;
	this.city = city;
	this.pincode = pincode;
}

@Override
public String toString() {
	return "NewStudent [id=" + id + ", name=" + name + ", city=" + city + ", pincode=" + pincode + "]";
}

@Override
public int hashCode() {
	return Objects.hash(city, id, name, pincode);
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	NewStudent other = (NewStudent) obj;
	return Objects.equals(city, other.city) && id == other.id && Objects.equals(name, other.name)
			&& pincode == other.pincode;
}

public int getId() {
	return id;
}

public void setId(int id) {
	this.id = id;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getCity() {
	return city;
}

public void setCity(String city) {
	this.city = city;
}

public int getPincode() {
	return pincode;
}

public void setPincode(int pincode) {
	this.pincode = pincode;
}

public NewStudent() {
	super();
}


}
