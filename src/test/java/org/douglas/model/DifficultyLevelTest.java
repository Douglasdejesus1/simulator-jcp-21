package org.douglas.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários para o sistema de 5 níveis de dificuldade
 * Testa a progressão: acertos diminuem dificuldade, erros aumentam
 */
public class DifficultyLevelTest {

    @Test
    public void testDefaultLevel() {
        // Todas as questões devem começar no Nível 5
        DifficultyLevel defaultLevel = DifficultyLevel.getDefault();
        assertEquals(DifficultyLevel.NIVEL_5, defaultLevel);
        assertEquals(5, defaultLevel.getLevel());
        assertEquals("Muito Difícil", defaultLevel.getDescription());
    }

    @Test
    public void testFromLevel() {
        assertEquals(DifficultyLevel.NIVEL_1, DifficultyLevel.fromLevel(1));
        assertEquals(DifficultyLevel.NIVEL_2, DifficultyLevel.fromLevel(2));
        assertEquals(DifficultyLevel.NIVEL_3, DifficultyLevel.fromLevel(3));
        assertEquals(DifficultyLevel.NIVEL_4, DifficultyLevel.fromLevel(4));
        assertEquals(DifficultyLevel.NIVEL_5, DifficultyLevel.fromLevel(5));
    }

    @Test
    public void testFromLevelInvalid() {
        // Valores inválidos devem retornar o padrão (Nível 5)
        assertEquals(DifficultyLevel.NIVEL_5, DifficultyLevel.fromLevel(0));
        assertEquals(DifficultyLevel.NIVEL_5, DifficultyLevel.fromLevel(6));
        assertEquals(DifficultyLevel.NIVEL_5, DifficultyLevel.fromLevel(99));
        assertEquals(DifficultyLevel.NIVEL_5, DifficultyLevel.fromLevel(-1));
    }

    @Test
    public void testDecreaseFromLevel5() {
        // Acerto no nível 5 deve ir para nível 4
        DifficultyLevel level = DifficultyLevel.NIVEL_5;
        DifficultyLevel decreased = level.decrease();
        assertEquals(DifficultyLevel.NIVEL_4, decreased);
        assertEquals(4, decreased.getLevel());
    }

    @Test
    public void testDecreaseFromLevel4() {
        // Acerto no nível 4 deve ir para nível 3
        DifficultyLevel level = DifficultyLevel.NIVEL_4;
        DifficultyLevel decreased = level.decrease();
        assertEquals(DifficultyLevel.NIVEL_3, decreased);
        assertEquals(3, decreased.getLevel());
    }

    @Test
    public void testDecreaseFromLevel3() {
        // Acerto no nível 3 deve ir para nível 2
        DifficultyLevel level = DifficultyLevel.NIVEL_3;
        DifficultyLevel decreased = level.decrease();
        assertEquals(DifficultyLevel.NIVEL_2, decreased);
        assertEquals(2, decreased.getLevel());
    }

    @Test
    public void testDecreaseFromLevel2() {
        // Acerto no nível 2 deve ir para nível 1
        DifficultyLevel level = DifficultyLevel.NIVEL_2;
        DifficultyLevel decreased = level.decrease();
        assertEquals(DifficultyLevel.NIVEL_1, decreased);
        assertEquals(1, decreased.getLevel());
    }

    @Test
    public void testDecreaseFromLevel1() {
        // Acerto no nível 1 deve permanecer no nível 1 (mínimo)
        DifficultyLevel level = DifficultyLevel.NIVEL_1;
        DifficultyLevel decreased = level.decrease();
        assertEquals(DifficultyLevel.NIVEL_1, decreased);
        assertEquals(1, decreased.getLevel());
    }

    @Test
    public void testIncreaseFromLevel1() {
        // Erro no nível 1 deve ir para nível 2
        DifficultyLevel level = DifficultyLevel.NIVEL_1;
        DifficultyLevel increased = level.increase();
        assertEquals(DifficultyLevel.NIVEL_2, increased);
        assertEquals(2, increased.getLevel());
    }

    @Test
    public void testIncreaseFromLevel2() {
        // Erro no nível 2 deve ir para nível 3
        DifficultyLevel level = DifficultyLevel.NIVEL_2;
        DifficultyLevel increased = level.increase();
        assertEquals(DifficultyLevel.NIVEL_3, increased);
        assertEquals(3, increased.getLevel());
    }

    @Test
    public void testIncreaseFromLevel3() {
        // Erro no nível 3 deve ir para nível 4
        DifficultyLevel level = DifficultyLevel.NIVEL_3;
        DifficultyLevel increased = level.increase();
        assertEquals(DifficultyLevel.NIVEL_4, increased);
        assertEquals(4, increased.getLevel());
    }

    @Test
    public void testIncreaseFromLevel4() {
        // Erro no nível 4 deve ir para nível 5
        DifficultyLevel level = DifficultyLevel.NIVEL_4;
        DifficultyLevel increased = level.increase();
        assertEquals(DifficultyLevel.NIVEL_5, increased);
        assertEquals(5, increased.getLevel());
    }

    @Test
    public void testIncreaseFromLevel5() {
        // Erro no nível 5 deve permanecer no nível 5 (máximo)
        DifficultyLevel level = DifficultyLevel.NIVEL_5;
        DifficultyLevel increased = level.increase();
        assertEquals(DifficultyLevel.NIVEL_5, increased);
        assertEquals(5, increased.getLevel());
    }

    @Test
    public void testProgressionFullCycle() {
        // Testar progressão completa: 5 -> 4 -> 3 -> 2 -> 1
        DifficultyLevel level = DifficultyLevel.NIVEL_5;

        level = level.decrease();
        assertEquals(4, level.getLevel());

        level = level.decrease();
        assertEquals(3, level.getLevel());

        level = level.decrease();
        assertEquals(2, level.getLevel());

        level = level.decrease();
        assertEquals(1, level.getLevel());

        // Tentar diminuir além do mínimo
        level = level.decrease();
        assertEquals(1, level.getLevel());
    }

    @Test
    public void testRegressionFullCycle() {
        // Testar regressão completa: 1 -> 2 -> 3 -> 4 -> 5
        DifficultyLevel level = DifficultyLevel.NIVEL_1;

        level = level.increase();
        assertEquals(2, level.getLevel());

        level = level.increase();
        assertEquals(3, level.getLevel());

        level = level.increase();
        assertEquals(4, level.getLevel());

        level = level.increase();
        assertEquals(5, level.getLevel());

        // Tentar aumentar além do máximo
        level = level.increase();
        assertEquals(5, level.getLevel());
    }

    @Test
    public void testMixedProgressionRegression() {
        // Testar acertos e erros alternados
        DifficultyLevel level = DifficultyLevel.NIVEL_5;

        // Acerto: 5 -> 4
        level = level.decrease();
        assertEquals(4, level.getLevel());

        // Erro: 4 -> 5
        level = level.increase();
        assertEquals(5, level.getLevel());

        // 2 Acertos: 5 -> 4 -> 3
        level = level.decrease().decrease();
        assertEquals(3, level.getLevel());

        // Erro: 3 -> 4
        level = level.increase();
        assertEquals(4, level.getLevel());

        // 3 Acertos: 4 -> 3 -> 2 -> 1
        level = level.decrease().decrease().decrease();
        assertEquals(1, level.getLevel());
    }

    @Test
    public void testToString() {
        assertEquals("Nível 1 - Muito Fácil", DifficultyLevel.NIVEL_1.toString());
        assertEquals("Nível 2 - Fácil", DifficultyLevel.NIVEL_2.toString());
        assertEquals("Nível 3 - Médio", DifficultyLevel.NIVEL_3.toString());
        assertEquals("Nível 4 - Difícil", DifficultyLevel.NIVEL_4.toString());
        assertEquals("Nível 5 - Muito Difícil", DifficultyLevel.NIVEL_5.toString());
    }

    @Test
    public void testGetDescription() {
        assertEquals("Muito Fácil", DifficultyLevel.NIVEL_1.getDescription());
        assertEquals("Fácil", DifficultyLevel.NIVEL_2.getDescription());
        assertEquals("Médio", DifficultyLevel.NIVEL_3.getDescription());
        assertEquals("Difícil", DifficultyLevel.NIVEL_4.getDescription());
        assertEquals("Muito Difícil", DifficultyLevel.NIVEL_5.getDescription());
    }

    @Test
    public void testGetLevel() {
        assertEquals(1, DifficultyLevel.NIVEL_1.getLevel());
        assertEquals(2, DifficultyLevel.NIVEL_2.getLevel());
        assertEquals(3, DifficultyLevel.NIVEL_3.getLevel());
        assertEquals(4, DifficultyLevel.NIVEL_4.getLevel());
        assertEquals(5, DifficultyLevel.NIVEL_5.getLevel());
    }
}
