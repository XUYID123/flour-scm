package com.flourscm;

import com.flourscm.mapper.CustomerMapper;
import com.flourscm.mapper.EmployeeMapper;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class FlourScmApplicationTests {

    @MockBean
    private EmployeeMapper employeeMapper;

    @MockBean
    private CustomerMapper customerMapper;

    @Test
    void contextLoads() {
    }
}
