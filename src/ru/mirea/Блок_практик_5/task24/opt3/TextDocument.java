package ru.mirea.Блок_практик_5.task24.opt3;

public class TextDocument implements IDocument {
    private String content;

    public TextDocument() {
        this("");
    }

    public TextDocument(String content) {
        this.content = content;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public void save() {
        System.out.println("Текстовый документ сохранен: " + content);
    }
}
