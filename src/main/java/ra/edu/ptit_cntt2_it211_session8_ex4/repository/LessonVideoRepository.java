package ra.edu.ptit_cntt2_it211_session8_ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session8_ex4.model.entity.LessonVideo;

@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}
