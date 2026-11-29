# Курсовая работа

Разработать приложение с графическим интерфейсом для заданий 1–4. Для этого приложения должна быть реализована возможность выбора из списка любого приложения, ввод входных данных и его выполнение. Модифицировать задания 1–4 так, чтобы весь вывод происходил в текстовых областях, защищённых от редактирования. Предусмотреть для заданий:
- 3 - выбор файлов словаря и текста для перевода, возможность ручного ввода текста
- 4 - ввод входных данных для методов

Отчёт по курсовой должен содержать титульный лист, диаграмму классов и перечень выполненных работ. Загружать отчёт нужно в сборщик отчётов курса на dl.

## Решение

Приложение на Swing (JDK 21), самодостаточный Java-проект без сборщика. Задания 1–4 взяты из лабораторий и адаптированы: вместо `System.out` используется интерфейс `Output`, реализация которой пишет в read-only `JTextArea`.

### Состав проекта

| Задание | Пакет | Примечание |
|---|---|---|
| 1. Стратегия перемещения героя | `coursework.task1` + `strategy` | `Hero`, `Point`, интерфейс `MovementStrategy` и три стратегии |
| 2. Аннотация и рефлексия | `coursework.task2` | `@Repeat`, `AnnotatedClass`, `AnnotatedMethodInvoker` |
| 3. Переводчик | `coursework.task3` + `exception` | `Dictionary`, `Translator`, собственные исключения |
| 4. Stream API | `coursework.task4` | `StreamTasks` — 6 статических методов |
| GUI | `coursework.ui`, `coursework.app`, `coursework.output` | `MainFrame`, панели заданий, `Output`, `TextAreaOutput` |

### Сборка и запуск

Из корня репозитория в PowerShell:

```powershell
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse -Filter *.java src).FullName
java -Dfile.encoding=UTF-8 -cp bin coursework.app.Main
```

Или через конфигурацию `.vscode/launch.json` для VS Code (Java Extension Pack).

### Входные данные

- `dictionary.txt` — пример словаря для задания 3.
- `text.txt` — пример текста для перевода.

### Отчёт

- `report/report.tex` — исходник LaTeX.
- `report/report.pdf` — собранный PDF.

Сборка отчёта:

```powershell
cd report
xelatex -interaction=nonstopmode -halt-on-error report.tex
xelatex -interaction=nonstopmode -halt-on-error report.tex
```

Сборка отчёта выполняется `pdflatex` (или `xelatex`) с пакетами `polyglossia`/`fontspec` и TikZ-диаграммой.
