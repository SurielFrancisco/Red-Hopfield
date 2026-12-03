# Red de Hopfield

Implementación en Java de una red de Hopfield que memoriza dos patrones de 2×2 y recupera uno a partir de una entrada.

## Funcionamiento

1. **Patrones**: `x1 = {{1,1},{1,0}}` y `x2 = {{0,0},{0,1}}`.
2. **Preprocesado**: se aplanan a vectores de 4 elementos y los `0` se convierten en `-1` (representación bipolar).
3. **Entrenamiento (regla de Hebb)**: `W = x1ᵀ·x1 + x2ᵀ·x2`, con la diagonal principal en cero.
4. **Recuperación asíncrona**: sobre la entrada `{1, -1, -1, 1}`, cada neurona se actualiza con `net = Σ W[i][j]·y[j]`:
   - `net > 0` → `1`
   - `net < 0` → `-1`
   - `net = 0` → conserva su valor
5. **Convergencia**: se repite hasta que ningún valor cambia o se llegan a 100 iteraciones.
6. Imprime la matriz `W`, la iteración de convergencia y el patrón recuperado.

## Ejecución

```bash
javac RedHopField.java
java RedHopField
```

## Personalización

Para probar otros patrones o entradas, modifica `x1`, `x2` e `input` en [RedHopField.java](RedHopField.java). Si cambia el tamaño del patrón, `n` se ajusta automáticamente (pero `input` debe tener `n` elementos).
