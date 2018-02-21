package model.entities;

/**
 * This class models a "pair" of elements.
 *
 * @param <X>
 *            The type of the first element of the pair
 * @param <Y>
 *            The type of the first element of the pair
 */

public class Pair<X, Y> {

        private X x;
        private Y y;

        /**
         * Pair constructor.
         *
         * @param firstParam
         *            The first element of the pair (type A)
         * @param secondParam
         *            The second element of the pair (type B)
         */
        public Pair(final X firstParam, final Y secondParam) {
                this.x = firstParam;
                this.y = secondParam;
        }

        /**
         * Getter of the first element (it's not a defensive copy!).
         *
         * @return The first element of the pair
         */
        public X getX() {
                return this.x;
        }

        /**
         * Getter of the second element (it's not a defensive copy!).
         *
         * @return The second element of the pair
         */
        public Y getY() {
                return this.y;
        }

        /**
         * Setter of the first element.
         *
         * @param x = The new first element of the pair
         */
        public void setX(final X x) {
                this.x = x;
        }

        /**
         * Setter of the second element.
         *
         * @param y = The new second element of the pair
         */
        public void setY(final Y y) {
                this.y = y;
        }

        /**
         * Convert the pair into a human-readable String.
         *
         * @return The resulting String
         */
        @Override
        public String toString() {
                return "<" + this.x + "," + this.y + ">";
        }

}
