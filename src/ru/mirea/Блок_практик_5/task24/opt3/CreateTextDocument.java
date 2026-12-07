package ru.mirea.Блок_практик_5.task24.opt3;

public class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument();
    }

    @Override
    public IDocument createOpen() {
        return new TextDocument("Пример текста из открытого документа");
    }
}
