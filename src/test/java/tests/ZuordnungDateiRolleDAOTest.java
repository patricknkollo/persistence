package tests;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import org.example.dto.MetaDataInputDto;
import org.example.dto.RolleDto;
import org.example.entities.ZuordnungDateiRolle;
import org.example.repositories.ZuordnungDateiRolleDAO;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
public class ZuordnungDateiRolleDAOTest {

    @Mock
    private EntityManager emMock;

    @Mock
    private RolleDto rolle;

    @Mock
    private TypedQuery<ZuordnungDateiRolle> zuordnungDateiRolleListTypedQuery;

    @Mock
    private Query query;

    @Mock
    private ZuordnungDateiRolle zuordnungDateiRolle;

    private MetaDataInputDto metaData = new MetaDataInputDto();

    private ZuordnungDateiRolleDAO cut;

    @BeforeEach
    public void setUp() throws SQLException, IOException {
        metaData.setRollen(List.of(rolle));
        metaData.setTechGueltigVon(new Date(2025, 03, 18));
        metaData.setTechGueltigBis(new Date(2025, 03, 20));
    }

    @Test
    @DisplayName(" liefert die Liste der Zuordnung Datei-Rolle von einer Datei")
    void test_getZuordnungDateiRollenByDateiId_Positiver_Fall() {
        Mockito.when(emMock.createQuery(Mockito.anyString(), Mockito.eq(ZuordnungDateiRolle.class))).thenReturn(zuordnungDateiRolleListTypedQuery);
        cut = new ZuordnungDateiRolleDAO(emMock);
        Mockito.when(zuordnungDateiRolleListTypedQuery.getResultList()).thenReturn(Arrays.asList(zuordnungDateiRolle));
        List<ZuordnungDateiRolle> res = cut.getZuordnungDateiRollenByDateiId(7L);

        assertThat(res).isNotNull().isInstanceOf(List.class).contains(zuordnungDateiRolle);
        Mockito.verify(zuordnungDateiRolleListTypedQuery, Mockito.times(1)).setParameter("id", 7L);
    }

    @Test
    @DisplayName(" wirft ein NoResultException")
    void test_getZuordnungDateiRollenByDateiId_negativer_Fall() {
        Mockito.when(emMock.createQuery(Mockito.anyString(), Mockito.eq(ZuordnungDateiRolle.class))).thenReturn(zuordnungDateiRolleListTypedQuery);
        cut = new ZuordnungDateiRolleDAO(emMock);
        List<ZuordnungDateiRolle> res = cut.getZuordnungDateiRollenByDateiId(7L);

        Assertions.assertEquals(new ArrayList<>(), res);
        Mockito.verify(zuordnungDateiRolleListTypedQuery, Mockito.times(1)).setParameter("id", 7L);
    }

    @Test
    @DisplayName(" lösche eine Zuordnung Datei-Rolle ")
    void test_deleteZuordnungDateiRolleTabelle_Positiver_Fall() {
        Mockito.when(emMock.createQuery(Mockito.anyString())).thenReturn(query);
        Mockito.when(emMock.createQuery(Mockito.anyString(), Mockito.eq(ZuordnungDateiRolle.class))).thenReturn(zuordnungDateiRolleListTypedQuery);
        Mockito.when(zuordnungDateiRolleListTypedQuery.getResultList()).thenReturn(Arrays.asList(zuordnungDateiRolle));
        cut = new ZuordnungDateiRolleDAO(emMock);
        Mockito.when(zuordnungDateiRolle.getDateiId()).thenReturn(7L);
        Mockito.when(query.executeUpdate()).thenReturn(9);

        List<ZuordnungDateiRolle> res = cut.deleteZuordnungDateiRolleByDateiId(7l, 8L);

        assertThat(res).isNotNull().isInstanceOf(List.class).contains(zuordnungDateiRolle);
        Mockito.verify(query, Mockito.times(1)).setParameter("dateiid", 7L);
    }

    @Test
    @DisplayName(" lösche eine Zuordnung Datei-Rolle - negativer Fall ")
    void test_deleteZuordnungDateiRolleTabelle_Negativer_Fall() {
        Mockito.when(emMock.createQuery(Mockito.anyString())).thenReturn(query);
        Mockito.when(emMock.createQuery(Mockito.anyString(), Mockito.eq(ZuordnungDateiRolle.class))).thenReturn(zuordnungDateiRolleListTypedQuery);
        Mockito.when(zuordnungDateiRolleListTypedQuery.getResultList()).thenReturn(Arrays.asList(zuordnungDateiRolle));
        cut = new ZuordnungDateiRolleDAO(emMock);
        Mockito.when(zuordnungDateiRolle.getDateiId()).thenReturn(7L);
        Mockito.when(query.executeUpdate()).thenThrow(NoResultException.class);

        List<ZuordnungDateiRolle> res = cut.deleteZuordnungDateiRolleByDateiId(7l, 8L);

        assertThat(res).isNotNull().isInstanceOf(List.class).contains(zuordnungDateiRolle);
        Mockito.verify(query, Mockito.times(1)).setParameter("dateiid", 7L);
    }
}
