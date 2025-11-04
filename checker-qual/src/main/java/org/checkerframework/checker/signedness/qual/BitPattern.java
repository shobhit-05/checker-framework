package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

/**
 * Indicates that the numeric value represents an uninterpreted sequence of bits rather than a
 * signed or unsigned numeric quantity. Operations on {@code @BitPattern} values should preserve the
 * underlying bit representation.
 *
 * <p>{@code @BitPattern} values are typically produced by methods such as {@link
 * java.lang.Double#doubleToLongBits(double)} or {@link java.lang.Float#floatToIntBits(float)} and
 * should only be manipulated with bitwise operations.
 *
 * @checker_framework.manual #signedness-checker Signedness Checker
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@SubtypeOf(UnknownSignedness.class)
public @interface BitPattern {}
