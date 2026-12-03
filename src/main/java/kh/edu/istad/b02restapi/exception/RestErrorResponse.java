package kh.edu.istad.b02restapi.exception;

import aQute.bnd.annotation.headers.BundleLicense;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RestErrorResponse <T>{
    private String message;
    private Integer status;
    private LocalDateTime timestamp;
    private T details;
}
