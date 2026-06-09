package dio.budgeting;

import dio.budgeting.application.PersistTransactionUseCase;
import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PersistTransactionUseCaseTest {

    @Test
    void shouldThrowWhenAmountNonPositive() {
        TransactionRepository repo = mock(TransactionRepository.class);
        PersistTransactionUseCase useCase = new PersistTransactionUseCase(repo);

        var input = new PersistTransactionInput("desc", 0, Category.GROCERIES);

        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
        verifyNoInteractions(repo);
    }

    @Test
    void shouldPersistWhenValid() {
        TransactionRepository repo = mock(TransactionRepository.class);
        when(repo.save(any(Transaction.class))).thenAnswer(invocation -> invocation.getArgument(0));

        PersistTransactionUseCase useCase = new PersistTransactionUseCase(repo);
        var input = new PersistTransactionInput("desc", 1000, Category.GROCERIES);

        var output = useCase.execute(input);

        assertEquals("desc", output.description());
        verify(repo, times(1)).save(any(Transaction.class));
    }
}
