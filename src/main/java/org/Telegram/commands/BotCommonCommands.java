package org.Telegram.commands;

public class BotCommonCommands {
    @AppBotCommand(name = "/hello", description = "when request hello", showInHelp = true)
    String hello(){
        return "Привет! Давно не виделись :)";
    }

    @AppBotCommand(name = "/bye", description = "when request bye", showInHelp = true)
    String bye(){
        return "Приходи снова!";
    }

    @AppBotCommand(name = "/help", description = "when request help", showInKeyboard = true)
    String help() {
        return "Вы воспользовались командой /help. Вам представлены все доступные команды бота";
    }

    @AppBotCommand(name = "/info", description = "show what bot doing", showInKeyboard = true)
    String info() {
        return "Бот меняет цвет картинки, киньке картинку в чат и проверьте как это работает";
    }
}
