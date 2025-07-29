#include <jni.h>
#include <uthash.h>
#include "native.h"

typedef struct  {
    EValue key;
    int value;
    UT_hash_handle hh;
} BlackMapEntry;

static BlackMapEntry *map = NULL;

static void add_map_entry(const EValue key, const int value) {
    BlackMapEntry *e = malloc(sizeof(BlackMapEntry));
    e->key = key;
    e->value = value;
    HASH_ADD_INT(map, key, e);
}

static int get_value(const EValue key) {
    BlackMapEntry *found;
    HASH_FIND_INT(map, &key, found);

    if (found) return found->value;

    return -1;
}

void set_map() {
    add_map_entry(VALUE_JOKER, 0);
    add_map_entry(VALUE_TWO, 2);
    add_map_entry(VALUE_THREE, 3);
    add_map_entry(VALUE_FOUR, 4);
    add_map_entry(VALUE_FIVE, 5);
    add_map_entry(VALUE_SIX, 6);
    add_map_entry(VALUE_SEVEN, 7);
    add_map_entry(VALUE_EIGHT, 8);
    add_map_entry(VALUE_NINE, 9);
    add_map_entry(VALUE_TEN, 10);
    add_map_entry(VALUE_JACK, 10);
    add_map_entry(VALUE_QUEEN, 10);
    add_map_entry(VALUE_KING, 10);
    add_map_entry(VALUE_ACE, 11);
}

int calculate_blackjack_score(const Card *cards, const int length) {

    int score = 0;
    int ace_count = 0;

    for (int i = 0; i < length; i++) {
        score += get_value(cards[i].value);
        if (cards[i].value == VALUE_ACE) ace_count++;
    }

    while (score > 21 && ace_count > 0) {
        score -= 10;
        ace_count--;
    }

    return score;
}

JNIEXPORT void JNICALL Java_com_anthony_cardGames_games_Blackjack_setMap(JNIEnv *e, jobject game) {
    set_map();
}

JNIEXPORT jint JNICALL Java_com_anthony_cardGames_games_Blackjack_calculateBlackjackScore (JNIEnv *env, jobject obj, jobject list) {

    jclass card_list = (*env)->GetObjectClass(env, list);
    jmethodID size_method = (*env)->GetMethodID(env, card_list, "size", "()I");
    jmethodID get_method = (*env)->GetMethodID(env, card_list, "get", "(I)Ljava/lang/Object;");

    jint list_size = (*env)->CallIntMethod(env, list, size_method);

    jclass card_class = (*env)->FindClass(env, "com/anthony/cardGames/data/Card");
    jmethodID getValue_method = (*env)->GetMethodID(env, card_class, "getValue", "()Lcom/anthony/cardGames/data/Value;");
    jmethodID getSuit_method = (*env)->GetMethodID(env, card_class, "getSuit", "()Lcom/anthony/cardGames/data/Suit;");

    jclass enum_class = (*env)->FindClass(env, "java/lang/Enum");
    jmethodID ordinal_method = (*env)->GetMethodID(env, enum_class, "ordinal", "()I");

    int ace_count = 0;
    jint score = 0;

    for (jint i = 0; i < list_size; i++) {
        jobject card_obj = (*env)->CallObjectMethod(env, list, get_method, i);

        jobject value_enum = (*env)->CallObjectMethod(env, card_obj, getValue_method);
        jobject suit_enum  = (*env)->CallObjectMethod(env, card_obj, getSuit_method);

        jint value_ordinal = (*env)->CallIntMethod(env, value_enum, ordinal_method);
        jint suit_ordinal = (*env)->CallIntMethod(env, suit_enum, ordinal_method);

        score += get_value((EValue) value_ordinal);
        if (value_ordinal == VALUE_ACE) ace_count++;

        (*env)->DeleteLocalRef(env, card_obj);
        (*env)->DeleteLocalRef(env, value_enum);
        (*env)->DeleteLocalRef(env, suit_enum);
    }


    while (score > 21 && ace_count > 0) {
        score -= 10;
        ace_count--;
    }

    return score;
}
