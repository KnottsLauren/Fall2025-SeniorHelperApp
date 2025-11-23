package edu.fscj.cop3024c.seniorhelper.service;

import edu.fscj.cop3024c.seniorhelper.model.CareLinkDto;
import edu.fscj.cop3024c.seniorhelper.entities.CareLink;
import edu.fscj.cop3024c.seniorhelper.entities.User;
import edu.fscj.cop3024c.seniorhelper.enums.Role;
import edu.fscj.cop3024c.seniorhelper.model.CareLinkDto;
import edu.fscj.cop3024c.seniorhelper.repository.CareLinkRepository;
import edu.fscj.cop3024c.seniorhelper.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class CareLinkServiceTest {

    @Mock
    private CareLinkRepository careLinkRepository;


    @InjectMocks
    private CareLinkService careLinkService;

    // Test findAll()
    @Test
    void findAll_ShouldReturnCareLinkList() {
        // Given
        User caregiver1 = new User();
        caregiver1.setId(1);
        caregiver1.setUsername("Caregiver1");
        caregiver1.setRole(Role.CAREGIVER);

        User senior1 = new User();
        senior1.setId(2);
        senior1.setUsername("Senior1");
        senior1.setRole(Role.SENIOR);

        when(careLinkRepository.findAllByCaregiver_Id(1)).thenReturn(Arrays.asList(caregiver1));
        when(careLinkRepository.findAllBySenior_Id(2)).thenReturn(Arrays.asList(senior1));

        List<CareLink> result = careLinkService.findAll();

        assertThat(result).isNotNull().hasSize(2);
        assertThat(result.get(0).getSenior()).isEqualTo("");
        verify(careLinkRepository, times(1)).findAll();
    }

    @Test
    void save_ShouldPersistCareLinkEntity() {
        CareLink careLinkToSave = new CareLink();
        User caregiver1 = new User();
        caregiver1.setId(1);
        caregiver1.setUsername("Caregiver1");
        caregiver1.setRole(Role.CAREGIVER);

        when(careLinkRepository.save(any(User.class))).thenReturn(caregiver1);

        CareLink result = careLinkService.link(1,1);

        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1);
        assertThat(result.getSenior()).isEqualTo(1);
        verify(careLinkRepository, times(1)).save(any(CareLink.class));
    }

    @Test
    void findById_ShouldReturnCareLinkDTO_WhenCareLinkExists() {
        User caregiver = new User();
        caregiver.setId(3);
        caregiver.setUsername("Caregiver3");
        caregiver.setRole(Role.CAREGIVER);


        when(careLinkRepository.findById(3)).thenReturn(Optional.of(caregiver));

        CareLinkDto dto = careLinkService.();

        assertThat(result).isNotNull();
        assertThat(result.getSenior()).isEqualTo("");
        verify(careLinkRepository, times(1)).findById(3);
    }

    @Test
    void deleteById_ShouldDeleteCareLink() {
        when(careLinkRepository.existsById(7)).thenReturn(true);
        careLinkService.remove(7, 7);

        verify(careLinkRepository, times(1)).deleteById(7);
    }

    @Test
    void deleteById_ShouldThrow_WhenCareLinkDoesNotExist() {
        Integer careLinkId = 99;
        when(careLinkRepository.existsById(careLinkId)).thenReturn(false);

        assertThatThrownBy(() -> careLinkService.remove(99,99)).isInstanceOf(RuntimeException.class).hasMessageContaining(String.valueOf(careLinkId));
    }
}
