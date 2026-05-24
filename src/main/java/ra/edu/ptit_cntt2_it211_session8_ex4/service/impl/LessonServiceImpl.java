package ra.edu.ptit_cntt2_it211_session8_ex4.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session8_ex4.exception.AccessDeniedException;
import ra.edu.ptit_cntt2_it211_session8_ex4.exception.ResourceNotFoundException;
import ra.edu.ptit_cntt2_it211_session8_ex4.model.entity.LessonVideo;
import ra.edu.ptit_cntt2_it211_session8_ex4.repository.LessonVideoRepository;
import ra.edu.ptit_cntt2_it211_session8_ex4.service.LessonService;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    private final LessonVideoRepository lessonVideoRepository;

    @Override
    public String watchLesson(Long lessonId, String username) {
        LessonVideo lesson = lessonVideoRepository.findById(lessonId).orElseThrow(() -> new ResourceNotFoundException("Lesson video not found"));

        if (!lesson.getIsFree()) {

            boolean purchased = false;

            if (!purchased) {
                throw new AccessDeniedException("You have not purchased this course yet.");
            }
        }

        return lesson.getVideoUrl();
    }
}
