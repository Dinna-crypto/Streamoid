package com.streamoid.assignment;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.hamcrest.Matchers.containsString;


@SpringBootTest
@AutoConfigureMockMvc
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testUploadValidCSV() throws Exception {
        String fileContent = "sku,name,brand,color,size,mrp,price,quantity\n" +
                             "SKU001,Product1,BrandA,Red,L,100,90,10\n";
        
        MockMultipartFile file = new MockMultipartFile(
            "file",
            "products.csv",
            "text/csv", 
            fileContent.getBytes() 
        );
        mockMvc.perform(multipart("/api/upload").file(file))
            .andExpect(status().isOk())
            .andExpect(content().string(containsString("successfully")));
    }
}

