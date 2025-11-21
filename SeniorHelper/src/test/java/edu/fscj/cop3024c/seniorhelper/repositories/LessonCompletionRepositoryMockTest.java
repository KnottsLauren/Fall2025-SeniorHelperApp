package edu.fscj.cop3024c.seniorhelper.repositories;

import edu.fscj.cop3024c.seniorhelper.entities.Lesson;
import edu.fscj.cop3024c.seniorhelper.entities.LessonCompletion;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.repository.LessonCompletionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Optional;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LessonCompletionRepositoryMockTest {

    @Mock
    private LessonCompletionRepository lessonCompletionRepository;

    @Test
    void findAllByUser_returnsConfiguredList() {
        User user = new User();
        user.setId(1);
        user.setUsername("alice");

        LessonCompletion c1 = new LessonCompletion();
        c1.setUser(user);
        LessonCompletion c2 = new LessonCompletion();
        c2.setUser(user);

        when(lessonCompletionRepository.findAllByUser(user))
                .thenReturn(List.of(c1, c2));

        List<LessonCompletion> result = lessonCompletionRepository.findAllByUser(user);

        assertThat(result).hasSize(2);
    }

    @Test
    void existsByUserAndLesson_returnsConfiguredBoolean() {
        User user = new User();
        user.setId(1);

        Lesson lesson = new Lesson();
        lesson.setId(10);

        when(lessonCompletionRepository.existsByUserAndLesson(user, lesson))
                .thenReturn(true);

        boolean exists = lessonCompletionRepository.existsByUserAndLesson(user, lesson);

        assertThat(exists).isTrue();
    }

    @Test
    void findByUserAndLesson_returnsConfiguredOptional() {
        User user = new User();
        user.setId(1);

        Lesson lesson = new Lesson();
        lesson.setId(10);

        LessonCompletion completion = new LessonCompletion();
        completion.setUser(user);
        completion.setLesson(lesson);

        when(lessonCompletionRepository.findByUserAndLesson(user, lesson))
                .thenReturn(Optional.of(completion));

        Optional<LessonCompletion> found =
                lessonCompletionRepository.findByUserAndLesson(user, lesson);

        assertThat(found).isPresent();
        assertThat(found.get().getUser()).isEqualTo(user);
        assertThat(found.get().getLesson()).isEqualTo(lesson);
    }
}
