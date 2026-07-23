//package ExcepitonHandlind;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import jakarta.servlet.http.HttpServletRequest; // أو javax.servlet حسب إصدار Spring Boot
//import java.time.LocalDateTime;
//
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(ResourceNotFoundException.class)
//    public ResponseEntity<ApiError> handleResourceNotFoundException(
//            ResourceNotFoundException ex,
//            HttpServletRequest request) {
//
//        // إنشاء كائن الـ DTO الذي صممناه سابقاً
//        ApiError apiError = new ApiError(
//                LocalDateTime.now(),
//                HttpStatus.NOT_FOUND.value(), // 404
//                ex.getMessage(),              // الرسالة القادمة من الإكسبشن
//                request.getRequestURI()       // المسار الذي حدث فيه الخطأ
//        );
//
//        // إرجاع الرد مع كود الحالة 404
//        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiError);
//    }
//}
//
