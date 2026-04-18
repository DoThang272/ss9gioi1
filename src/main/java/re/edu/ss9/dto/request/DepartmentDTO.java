package re.edu.ss9.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDTO {
    @NotBlank(message = "Phòng ban không được để trống")
    @Size(min = 5, max = 50, message = "Tên phòng ban phải có độ dài từ 5 đến 50 ký tự")
    private String name;
    
    @Size(max = 100, message = "Mô tả phòng ban không được vượt quá 100 ký tự")
    private String description;
}
