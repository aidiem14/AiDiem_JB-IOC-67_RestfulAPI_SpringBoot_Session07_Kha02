package stringbootrestapi.recruitpro.model.dto.request;

import jakarta.validation.constraints.*;

public class CandidateCreateDTO {
    @NotBlank(message = "Full Name cannot be empty")
    @Size(min = 5, max = 50, message = "Độ dài phải từ 5-50 ký tự")
    private String fullName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Đúng định dạng email")
    private String email;

    @NotNull(message = "Age cannot be null")
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @NotNull(message = "Năm kinh nghiệm không được để trống")
    @Min(value = 0, message = "Số nguyên, không âm (>= 0)")
    private Integer yearsOfExperience;

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public Integer getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(Integer yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }
}
