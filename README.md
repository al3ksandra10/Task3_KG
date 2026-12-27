## Состав и архитектура

- `ObjReaderInitial/src/com/cgvsu/math/` — базовые векторные типы (`Vector2f`, `Vector3f` с константой `EPS` и переопределёнными `equals`/`hashCode`).
- `ObjReaderInitial/src/com/cgvsu/model/`
  - `SceneObject` — интерфейс объекта сцены (`getName()`, `getModel()`).
  - `ModelSceneObject` — реализация `SceneObject` для `Model`.
  - `Scene` — контейнер сцены (`addObject`, `removeObject`, `contains`, `getObjectCount`, `clear`, `getObjects`).
  - `Model` — хранение вершин, текстурных координат, нормалей и полигонов; методы добавления (`addVertex`, `addTextureVertex`, `addNormal`, `addPolygon`), проверки наличия (`containsVertex`, `containsPolygon`), подсчёта и удаления (`removePolygon`, `clearPolygons`, `removeVertex`, `removeVertices`).
  - `Polygon` — хранение индексов и сдвиг индексов при удалении вершин.
  - `VertexRemover` — удаление одной или нескольких вершин с удалением инцидентных полигонов и пересчётом оставшихся индексов.
- `ObjReaderInitial/src/com/cgvsu/objreader/` — парсер OBJ (`ObjReader`, `ObjReaderException`).
- `ObjReaderInitial/src/com/cgvsu/Main.java` — консольный сценарий загрузки модели, добавления в `Scene` и удаления вершин.
- `ObjReaderInitial/tests/` — модульные тесты JUnit 5 (`VertexRemoverTest`, `ObjReaderTest`).[cite: 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16]

## Тестовая модель (`kg.txt`)

В качестве минимального примера используется модель квадрата из двух треугольников в плоскости XY (4 вершины с 1-based индексацией и 2 полигона):

```obj
v 0 0 0
v 1 0 0
v 0 1 0
v 1 1 0
f 1 2 3
f 2 4 3
```[cite: 7, 20]

### Инструкция по использованию `kg.txt`

1. Разместите файл `kg.txt` в репозитории (например, в корне проекта или в каталоге `models/kg.txt`) и включите его в коммит при необходимости[cite: 20].
2. Откройте проект в IntelliJ IDEA и перейдите к классу `ObjReaderInitial/src/com/cgvsu/Main.java`[cite: 4, 17].
3. Запустите `Main.main` и в ответ на запрос пути к `.obj`-файлу укажите путь к `kg.txt` (относительно рабочего каталога запуска или абсолютный путь)[cite: 4, 20].
4. Убедитесь по выводу начального состояния, что загружены 4 вершины и 2 полигона, а модель добавлена в `Scene` через `ModelSceneObject`[cite: 4, 7, 12, 20].
5. Введите номера вершин для удаления в 1-based формате через пробел или запятую либо `q` для завершения:
   - значение `1` удаляет первый полигон (`1 2 3`) и сдвигает индексы во втором полигоне;
   - значение `2` удаляет оба полигона, так как вершина `2` является общей для обоих треугольников[cite: 4, 6, 20].
6. Проверьте итоговую статистику сцены и модели после выполнения операции[cite: 4].

## Запуск модульных тестов

1. Откройте `ObjReaderInitial/tests/com/cgvsu/model/VertexRemoverTest.java` и `ObjReaderInitial/tests/com/cgvsu/objreader/ObjReaderTest.java`[cite: 5, 6, 17].
2. Запустите тесты с помощью JUnit 5 и убедитесь, что проверки CRUD-методов, контейнера `Scene` и пересчёта индексов проходят успешно[cite: 5, 6, 11, 16].
