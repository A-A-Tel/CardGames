#ifndef NATIVE_H
#define NATIVE_H

typedef enum {
    VALUE_JOKER,
    VALUE_TWO,
    VALUE_THREE,
    VALUE_FOUR,
    VALUE_FIVE,
    VALUE_SIX,
    VALUE_SEVEN,
    VALUE_EIGHT,
    VALUE_NINE,
    VALUE_TEN,
    VALUE_JACK,
    VALUE_QUEEN,
    VALUE_KING,
    VALUE_ACE
} EValue;

typedef enum {
    SUIT_HEARTS,
    SUIT_CLUBS,
    SUIT_DIAMONDS,
    SUIT_SPADES
} ESuit;

typedef struct {
    ESuit suit;
    EValue value;
} Card;

#endif // NATIVE_H