package ca.gc.hc.sdp.api.repository;

import java.util.ArrayList;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql"})
public class ICvRequestorProfilesRepositoryTest {
	@Autowired
	private ICvRequestorProfilesRepository repository;

	@Test
	void testFindRequestorByUserId() {
		CvRequestorProfiles requestor = repository.findRequestorByUserId("0dcebfb9a22e49e0af3debedc72bf806");
		Assertions.assertThat(requestor).isNotNull();
		Assertions.assertThat(requestor.getLastName()).isEqualTo("Kubicek");
	}

	@Test
	void testGetRequestorsBySearchString() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsBySearchString("kub");
		Assertions.assertThat(requestors.size()).isEqualTo(1);
	}

	@Test
	void testGetRequestorsBySearchStringAndHaveAccount() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsBySearchStringAndHaveAccount("kub");
		Assertions.assertThat(requestors.size()).isEqualTo(1);
	}

	@Test
	void testGetRequestorsBySearchStringAndHaveNoAccount() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsBySearchStringAndHaveNoAccount("nessp");
		Assertions.assertThat(requestors.size()).isEqualTo(1);
	}

	@Test
	void testGetRequestorsHaveAccount() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsHaveAccount();
		Assertions.assertThat(requestors.size()).isEqualTo(45);
	}

	@Test
	void testGetRequestorsHaveAccountToDisplay() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsHaveAccountToDisplay();
		Assertions.assertThat(requestors.size()).isEqualTo(2);
		Assertions.assertThat(requestors.get(0).getLastName()).isEqualTo("Han");
	}

	@Test
	void testGetRequestorsHaveNoAccount() {
		ArrayList<CvRequestorProfiles> requestors = repository.getRequestorsHaveNoAccount();
		Assertions.assertThat(requestors.size()).isEqualTo(1);
	}
}
