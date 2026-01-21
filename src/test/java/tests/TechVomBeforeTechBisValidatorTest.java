package tests;

import jakarta.validation.ClockProvider;
import jakarta.validation.ConstraintValidatorContext;
import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.example.validators.TechVomBeforeTechBisValidator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TechVomBeforeTechBisValidatorTest {

    private TechVomBeforeTechBisValidator cut;
    @Mock
    private RolleDto rolle1;
    @Mock
    private RolleDto rolle2;
    private MetaDataInputDto metaDataInputDto = new MetaDataInputDto();
    private List<RolleDto> rolleDtos = new ArrayList<>();

    @BeforeEach
    void setUp(){
        rolle1 = new RolleDto();
        rolle2 = new RolleDto();
        rolle1.setId(1L);
        rolle2.setId(2L);
        rolleDtos = List.of(rolle1, rolle2);
        cut = new TechVomBeforeTechBisValidator();
    }

    @Test
    void test_IsValid_normal_fall(){
        rolleDtos = List.of(rolle1, rolle2);
        metaDataInputDto = new MetaDataInputDto();
        metaDataInputDto.setRollen(rolleDtos);
        metaDataInputDto.setTechGueltigVon(new Date(2025,3,1));
        metaDataInputDto.setTechGueltigVon(new Date(2025,2,2));
        Assertions.assertTrue(cut.isValid(metaDataInputDto, context));
    }
    @Test
    void test_IsValid_TechVom_undTechBis_Null_case(){
        rolleDtos = List.of(rolle1, rolle2);
        Assertions.assertTrue(cut.isValid(new MetaDataInputDto(), context));
    }

    @Test
    void test_IsValid_techVom_liegt_nach_techBis_fall(){
        rolleDtos = List.of(rolle1, rolle2);
        metaDataInputDto = new MetaDataInputDto();
        metaDataInputDto.setRollen(rolleDtos);
        metaDataInputDto.setTechGueltigVon(new Date(2025,4,1));
        metaDataInputDto.setTechGueltigBis(new Date(2025,2,2));
        Assertions.assertFalse(cut.isValid(metaDataInputDto, context));
    }

    private ConstraintValidatorContext context = new ConstraintValidatorContext() {
        @Override
        public void disableDefaultConstraintViolation() {

        }

        @Override
        public String getDefaultConstraintMessageTemplate() {
            return null;
        }

        @Override
        public ClockProvider getClockProvider() {
            return null;
        }

        @Override
        public ConstraintViolationBuilder buildConstraintViolationWithTemplate(String s) {
            return builder;
        }

        @Override
        public <T> T unwrap(Class<T> aClass) {
            return null;
        }
    };

    private ConstraintValidatorContext.ConstraintViolationBuilder builder = new ConstraintValidatorContext.ConstraintViolationBuilder() {
        @Override
        public NodeBuilderDefinedContext addNode(String s) {
            return null;
        }

        @Override
        public NodeBuilderCustomizableContext addPropertyNode(String s) {
            return nodeBuilderCustomizableContext;
        }

        @Override
        public LeafNodeBuilderCustomizableContext addBeanNode() {
            return null;
        }

        @Override
        public ContainerElementNodeBuilderCustomizableContext addContainerElementNode(String s, Class<?> aClass, Integer integer) {
            return null;
        }

        @Override
        public NodeBuilderDefinedContext addParameterNode(int i) {
            return null;
        }

        @Override
        public ConstraintValidatorContext addConstraintViolation() {
            return null;
        }
    };

    private ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext nodeBuilderCustomizableContext = new ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext() {
        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.NodeContextBuilder inIterable() {
            return null;
        }

        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext inContainer(Class<?> aClass, Integer integer) {
            return null;
        }

        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext addNode(String s) {
            return null;
        }

        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.NodeBuilderCustomizableContext addPropertyNode(String s) {
            return null;
        }

        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.LeafNodeBuilderCustomizableContext addBeanNode() {
            return null;
        }

        @Override
        public ConstraintValidatorContext.ConstraintViolationBuilder.ContainerElementNodeBuilderCustomizableContext addContainerElementNode(String s, Class<?> aClass, Integer integer) {
            return null;
        }

        @Override
        public ConstraintValidatorContext addConstraintViolation() {
            return context;
        }
    };
}
