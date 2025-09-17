package tech.mhuang.pacebox.core.tuple;


/**
 * Pair
 *
 * @param <L> 左
 * @param <R> 右
 * @author mhuang
 * @since 1.1.10
 */
public record Pair<L, R>(L left,R right)  {

    public static <L, R> Pair<L, R> of(L left, R right) {
        return new Pair<>(left,right);
    }
}
