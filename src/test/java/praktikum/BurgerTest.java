package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.assertj.core.api.SoftAssertions;

import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class BurgerTest {

    private Burger burger;

    @Mock
    private Bun mockBun;

    @Mock
    private Ingredient mockSauceIngredient;

    @Mock
    private Ingredient mockFillingIngredient;

    @Mock
    private Ingredient mockCheeseIngredient;

    @Before
    public void setUp() {
        burger = new Burger();
    }

    @Test
    public void setBunsTest() {
        burger.setBuns(mockBun);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.bun)
                .as("Метод setBuns() должен устанавливать булочку")
                .isEqualTo(mockBun);
        softAssertions.assertThat(burger.bun)
                .as("Булочка не должна быть null после установки")
                .isNotNull();
        softAssertions.assertAll();
    }

    @Test
    public void addIngredientTest() {
        burger.addIngredient(mockSauceIngredient);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.ingredients)
                .as("Список ингредиентов должен содержать добавленный элемент")
                .contains(mockSauceIngredient);
        softAssertions.assertThat(burger.ingredients.size())
                .as("Размер списка должен быть 1 после добавления")
                .isEqualTo(1);
        softAssertions.assertAll();
    }
    @Test
    public void removeIngredientTest() {
        burger.addIngredient(mockSauceIngredient);
        burger.addIngredient(mockFillingIngredient);
        burger.removeIngredient(0);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.ingredients)
                .as("После удаления не должен содержать первый элемент")
                .doesNotContain(mockSauceIngredient);
        softAssertions.assertThat(burger.ingredients)
                .as("После удаления должен содержать второй элемент")
                .contains(mockFillingIngredient);
        softAssertions.assertThat(burger.ingredients.size())
                .as("Размер списка должен быть 1 после удаления")
                .isEqualTo(1);
        softAssertions.assertAll();
    }

    @Test(expected = IndexOutOfBoundsException.class)
    public void removeIngredientWithInvalidIndexTest() {
        burger.addIngredient(mockSauceIngredient);
        burger.removeIngredient(5);
    }

    @Test
    public void moveIngredientTest() {
        burger.addIngredient(mockSauceIngredient);
        burger.addIngredient(mockFillingIngredient);
        burger.moveIngredient(1, 0);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.ingredients.get(0))
                .as("Метод moveIngredient() должен переместить ингредиент на позицию 0")
                .isEqualTo(mockFillingIngredient);
        softAssertions.assertThat(burger.ingredients.get(1))
                .as("Метод moveIngredient() должен корректно обновить остальные ингредиенты")
                .isEqualTo(mockSauceIngredient);
        softAssertions.assertAll();
    }

    @Test
    public void getPriceTest() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauceIngredient.getPrice()).thenReturn(50.0f);
        when(mockFillingIngredient.getPrice()).thenReturn(75.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauceIngredient);
        burger.addIngredient(mockFillingIngredient);

        float expectedPrice = 100.0f * 2 + 50.0f + 75.0f; // 325.0f

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.getPrice())
                .as("Цена должна быть корректно вычислена: булочка*2 + сумма ингредиентов")
                .isEqualTo(expectedPrice);
        softAssertions.assertThat(burger.getPrice())
                .as("Цена должна учитывать две булочки")
                .isGreaterThan(200.0f);
        softAssertions.assertAll();
    }
    @Test
    public void getPriceWithZeroPriceBunTest() {
        when(mockBun.getPrice()).thenReturn(0.0f);

        burger.setBuns(mockBun);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.getPrice())
                .as("Цена бургера с булочкой за 0 должна быть 0")
                .isEqualTo(0.0f);
        softAssertions.assertThat(burger.getPrice())
                .as("Цена должна быть неотрицательной")
                .isGreaterThanOrEqualTo(0.0f);
        softAssertions.assertAll();
    }

    @Test
    public void getPriceWithOnlyBunTest() {
        when(mockBun.getPrice()).thenReturn(100.0f);

        burger.setBuns(mockBun);

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.getPrice())
                .as("Цена бургера только с булочкой должна быть 200.0f (100*2)")
                .isEqualTo(200.0f);
        softAssertions.assertAll();
    }

    @Test
    public void getPriceWithOneIngredientTest() {
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauceIngredient.getPrice()).thenReturn(50.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauceIngredient);

        float expectedPrice = 100.0f * 2 + 50.0f; // 250.0f

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(burger.getPrice())
                .as("Цена бургера с булочкой и одним ингредиентом должна быть 250.0f (100*2 + 50)")
                .isEqualTo(expectedPrice);
        softAssertions.assertAll();
    }

    @Test
    public void getReceiptTest() {
        when(mockBun.getName()).thenReturn("black bun");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauceIngredient.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauceIngredient.getName()).thenReturn("hot sauce");
        when(mockSauceIngredient.getPrice()).thenReturn(50.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauceIngredient);

        String receipt = burger.getReceipt();

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать название булочки")
                .contains("black bun");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать тип ингредиента в нижнем регистре")
                .contains("sauce");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать название ингредиента")
                .contains("hot sauce");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать общую цену")
                .contains("Price:");
        softAssertions.assertAll();
    }

    @Test
    public void getReceiptFormatTest() {
        when(mockBun.getName()).thenReturn("Test Bun");
        when(mockBun.getPrice()).thenReturn(150.5f);

        burger.setBuns(mockBun);

        String receipt = burger.getReceipt();

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(receipt)
                .as("Чек должен начинаться и заканчиваться булочкой")
                .contains("(==== Test Bun ====)");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать цену")
                .contains("Price:");
        // Проверяем, что булочка встречается ровно 2 раза (в начале и в конце)
        softAssertions.assertThat(receipt.split("\\(==== Test Bun ====\\)", -1).length - 1)
                .as("Булочка должна встречаться в чеке 2 раза")
                .isEqualTo(2);
        softAssertions.assertAll();
    }
    @Test
    public void getReceiptWithMultipleIngredientsTest() {
        when(mockBun.getName()).thenReturn("Test Bun");
        when(mockBun.getPrice()).thenReturn(100.0f);
        when(mockSauceIngredient.getType()).thenReturn(IngredientType.SAUCE);
        when(mockSauceIngredient.getName()).thenReturn("Sauce 1");
        when(mockSauceIngredient.getPrice()).thenReturn(50.0f);
        when(mockFillingIngredient.getType()).thenReturn(IngredientType.FILLING);
        when(mockFillingIngredient.getName()).thenReturn("Filling 1");
        when(mockFillingIngredient.getPrice()).thenReturn(75.0f);

        burger.setBuns(mockBun);
        burger.addIngredient(mockSauceIngredient);
        burger.addIngredient(mockFillingIngredient);

        String receipt = burger.getReceipt();

        SoftAssertions softAssertions = new SoftAssertions();
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать оба ингредиента")
                .contains("Sauce 1", "Filling 1");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать оба типа ингредиентов")
                .contains("sauce", "filling");
        softAssertions.assertThat(receipt)
                .as("Чек должен содержать цену")
                .contains("Price:");
        softAssertions.assertAll();
    }
}