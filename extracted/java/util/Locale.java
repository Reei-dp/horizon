/*
 * Copyright (C) 2014 The Android Open Source Project
 * Copyright (c) 1996, 2023, Oracle and/or its affiliates. All rights reserved.
 * DO NOT ALTER OR REMOVE COPYRIGHT NOTICES OR THIS FILE HEADER.
 *
 * This code is free software; you can redistribute it and/or modify it
 * under the terms of the GNU General Public License version 2 only, as
 * published by the Free Software Foundation.  Oracle designates this
 * particular file as subject to the "Classpath" exception as provided
 * by Oracle in the LICENSE file that accompanied this code.
 *
 * This code is distributed in the hope that it will be useful, but WITHOUT
 * ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or
 * FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License
 * version 2 for more details (a copy is included in the LICENSE file that
 * accompanied this code).
 *
 * You should have received a copy of the GNU General Public License version
 * 2 along with this work; if not, write to the Free Software Foundation,
 * Inc., 51 Franklin St, Fifth Floor, Boston, MA 02110-1301 USA.
 *
 * Please contact Oracle, 500 Oracle Parkway, Redwood Shores, CA 94065 USA
 * or visit www.oracle.com if you need additional information or have any
 * questions.
 */

/*
 * (C) Copyright Taligent, Inc. 1996, 1997 - All Rights Reserved
 * (C) Copyright IBM Corp. 1996 - 1998 - All Rights Reserved
 *
 * The original version of this source code and documentation
 * is copyrighted and owned by Taligent, Inc., a wholly-owned
 * subsidiary of IBM. These materials are provided under terms
 * of a License Agreement between Taligent and Sun. This technology
 * is protected by multiple US and International patents.
 *
 * This notice and attribution to Taligent may not be removed.
 * Taligent is a registered trademark of Taligent, Inc.
 *
 */


package java.util;


/**
 * A {@code Locale} object represents a specific geographical, political,
 * or cultural region. An operation that requires a {@code Locale} to perform
 * its task is called <em>locale-sensitive</em> and uses the {@code Locale}
 * to tailor information for the user. For example, displaying a number
 * is a locale-sensitive operation&mdash; the number should be formatted
 * according to the customs and conventions of the user's native country,
 * region, or culture.
 *
 * <p> The {@code Locale} class implements IETF BCP 47 which is composed of
 * <a href="https://tools.ietf.org/html/rfc4647">RFC 4647 "Matching of Language
 * Tags"</a> and <a href="https://tools.ietf.org/html/rfc5646">RFC 5646 "Tags
 * for Identifying Languages"</a> with support for the LDML (UTS#35, "Unicode
 * Locale Data Markup Language") BCP 47-compatible extensions for locale data
 * exchange.
 *
 * <p> A {@code Locale} object logically consists of the fields
 * described below.
 *
 * <dl>
 *   <dt><a id="def_language"><b>language</b></a></dt>
 *
 *   <dd>ISO 639 alpha-2 or alpha-3 language code, or registered
 *   language subtags up to 8 alpha letters (for future enhancements).
 *   When a language has both an alpha-2 code and an alpha-3 code, the
 *   alpha-2 code must be used.  You can find a full list of valid
 *   language codes in the IANA Language Subtag Registry (search for
 *   "Type: language").  The language field is case insensitive, but
 *   {@code Locale} always canonicalizes to lower case.</dd>
 *
 *   <dd>Well-formed language values have the form
 *   <code>[a-zA-Z]{2,8}</code>.  Note that this is not the full
 *   BCP47 language production, since it excludes extlang.  They are
 *   not needed since modern three-letter language codes replace
 *   them.</dd>
 *
 *   <dd>Example: "en" (English), "ja" (Japanese), "kok" (Konkani)</dd>
 *
 *   <dt><a id="def_script"><b>script</b></a></dt>
 *
 *   <dd>ISO 15924 alpha-4 script code.  You can find a full list of
 *   valid script codes in the IANA Language Subtag Registry (search
 *   for "Type: script").  The script field is case insensitive, but
 *   {@code Locale} always canonicalizes to title case (the first
 *   letter is upper case and the rest of the letters are lower
 *   case).</dd>
 *
 *   <dd>Well-formed script values have the form
 *   <code>[a-zA-Z]{4}</code></dd>
 *
 *   <dd>Example: "Latn" (Latin), "Cyrl" (Cyrillic)</dd>
 *
 *   <dt><a id="def_region"><b>country (region)</b></a></dt>
 *
 *   <dd>ISO 3166 alpha-2 country code or UN M.49 numeric-3 area code.
 *   You can find a full list of valid country and region codes in the
 *   IANA Language Subtag Registry (search for "Type: region").  The
 *   country (region) field is case insensitive, but
 *   {@code Locale} always canonicalizes to upper case.</dd>
 *
 *   <dd>Well-formed country/region values have
 *   the form <code>[a-zA-Z]{2} | [0-9]{3}</code></dd>
 *
 *   <dd>Example: "US" (United States), "FR" (France), "029"
 *   (Caribbean)</dd>
 *
 *   <dt><a id="def_variant"><b>variant</b></a></dt>
 *
 *   <dd>Any arbitrary value used to indicate a variation of a
 *   {@code Locale}.  Where there are two or more variant values
 *   each indicating its own semantics, these values should be ordered
 *   by importance, with most important first, separated by
 *   underscore('_').  The variant field is case sensitive.</dd>
 *
 *   <dd>Note: IETF BCP 47 places syntactic restrictions on variant
 *   subtags.  Also BCP 47 subtags are strictly used to indicate
 *   additional variations that define a language or its dialects that
 *   are not covered by any combinations of language, script and
 *   region subtags.  You can find a full list of valid variant codes
 *   in the IANA Language Subtag Registry (search for "Type: variant").
 *
 *   <p>However, the variant field in {@code Locale} has
 *   historically been used for any kind of variation, not just
 *   language variations.  For example, some supported variants
 *   available in Java SE Runtime Environments indicate alternative
 *   cultural behaviors such as calendar type or number script.  In
 *   BCP 47 this kind of information, which does not identify the
 *   language, is supported by extension subtags or private use
 *   subtags.</dd>
 *
 *   <dd>Well-formed variant values have the form <code>SUBTAG
 *   (('_'|'-') SUBTAG)*</code> where <code>SUBTAG =
 *   [0-9][0-9a-zA-Z]{3} | [0-9a-zA-Z]{5,8}</code>. (Note: BCP 47 only
 *   uses hyphen ('-') as a delimiter, this is more lenient).</dd>
 *
 *   <dd>Example: "polyton" (Polytonic Greek), "POSIX"</dd>
 *
 *   <dt><a id="def_extensions"><b>extensions</b></a></dt>
 *
 *   <dd>A map from single character keys to string values, indicating
 *   extensions apart from language identification.  The extensions in
 *   {@code Locale} implement the semantics and syntax of BCP 47
 *   extension subtags and private use subtags. The extensions are
 *   case insensitive, but {@code Locale} canonicalizes all
 *   extension keys and values to lower case. Note that extensions
 *   cannot have empty values.</dd>
 *
 *   <dd>Well-formed keys are single characters from the set
 *   {@code [0-9a-zA-Z]}.  Well-formed values have the form
 *   {@code SUBTAG ('-' SUBTAG)*} where for the key 'x'
 *   <code>SUBTAG = [0-9a-zA-Z]{1,8}</code> and for other keys
 *   <code>SUBTAG = [0-9a-zA-Z]{2,8}</code> (that is, 'x' allows
 *   single-character subtags).</dd>
 *
 *   <dd>Example: key="u"/value="ca-japanese" (Japanese Calendar),
 *   key="x"/value="java-1-7"</dd>
 * </dl>
 *
 * <b>Note:</b> Although BCP 47 requires field values to be registered
 * in the IANA Language Subtag Registry, the {@code Locale} class
 * does not provide any validation features.  The {@code Builder}
 * only checks if an individual field satisfies the syntactic
 * requirement (is well-formed), but does not validate the value
 * itself.  See {@link java.util.Locale.Builder Builder} for details.
 *
 * <h2><a id="def_locale_extension">Unicode locale/language extension</a></h2>
 *
 * <p>UTS#35, "Unicode Locale Data Markup Language" defines optional
 * attributes and keywords to override or refine the default behavior
 * associated with a locale.  A keyword is represented by a pair of
 * key and type.  For example, "nu-thai" indicates that Thai local
 * digits (value:"thai") should be used for formatting numbers
 * (key:"nu").
 *
 * <p>The keywords are mapped to a BCP 47 extension value using the
 * extension key 'u' ({@link #UNICODE_LOCALE_EXTENSION}).  The above
 * example, "nu-thai", becomes the extension "u-nu-thai".
 *
 * <p>Thus, when a {@code Locale} object contains Unicode locale
 * attributes and keywords,
 * {@code getExtension(UNICODE_LOCALE_EXTENSION)} will return a
 * String representing this information, for example, "nu-thai".  The
 * {@code Locale} class also provides {@link
 * #getUnicodeLocaleAttributes}, {@link #getUnicodeLocaleKeys}, and
 * {@link #getUnicodeLocaleType} which allow you to access Unicode
 * locale attributes and key/type pairs directly.  When represented as
 * a string, the Unicode Locale Extension lists attributes
 * alphabetically, followed by key/type sequences with keys listed
 * alphabetically (the order of subtags comprising a key's type is
 * fixed when the type is defined)
 *
 * <p>A well-formed locale key has the form
 * <code>[0-9a-zA-Z]{2}</code>.  A well-formed locale type has the
 * form <code>"" | [0-9a-zA-Z]{3,8} ('-' [0-9a-zA-Z]{3,8})*</code> (it
 * can be empty, or a series of subtags 3-8 alphanums in length).  A
 * well-formed locale attribute has the form
 * <code>[0-9a-zA-Z]{3,8}</code> (it is a single subtag with the same
 * form as a locale type subtag).
 *
 * <p>The Unicode locale extension specifies optional behavior in
 * locale-sensitive services.  Although the LDML specification defines
 * various keys and values, actual locale-sensitive service
 * implementations in a Java Runtime Environment might not support any
 * particular Unicode locale attributes or key/type pairs.
 *
 * <h3><a id="ObtainingLocale">Obtaining a Locale</a></h3>
 *
 * <p>There are several ways to obtain a {@code Locale}
 * object.
 *
 * <h4>Builder</h4>
 *
 * <p>Using {@link java.util.Locale.Builder Builder} you can construct a {@code Locale} object
 * that conforms to BCP 47 syntax.
 *
 * <h4>Factory Methods</h4>
 *
 * <p>The method {@link #forLanguageTag} obtains a {@code Locale}
 * object for a well-formed BCP 47 language tag. The method
 * {@link #of(java.lang.String,java.lang.String,java.lang.String)} and its overloads obtain a
 * {@code Locale} object from given {@code language}, {@code country},
 * and/or {@code variant} defined above.
 *
 * <h4>Locale Constants</h4>
 *
 * <p>The {@code Locale} class provides a number of convenient constants
 * that you can use to obtain {@code Locale} objects for commonly used
 * locales. For example, {@code Locale.US} is the {@code Locale} object
 * for the United States.
 *
 * <h3><a id="LocaleMatching">Locale Matching</a></h3>
 *
 * <p>If an application or a system is internationalized and provides localized
 * resources for multiple locales, it sometimes needs to find one or more
 * locales (or language tags) which meet each user's specific preferences. Note
 * that a term "language tag" is used interchangeably with "locale" in this
 * locale matching documentation.
 *
 * <p>In order to do matching a user's preferred locales to a set of language
 * tags, <a href="https://tools.ietf.org/html/rfc4647">RFC 4647 Matching of
 * Language Tags</a> defines two mechanisms: filtering and lookup.
 * <em>Filtering</em> is used to get all matching locales, whereas
 * <em>lookup</em> is to choose the best matching locale.
 * Matching is done case-insensitively. These matching mechanisms are described
 * in the following sections.
 *
 * <p>A user's preference is called a <em>Language Priority List</em> and is
 * expressed as a list of language ranges. There are syntactically two types of
 * language ranges: basic and extended. See
 * {@link java.util.Locale.LanguageRange Locale.LanguageRange} for details.
 *
 * <h4>Filtering</h4>
 *
 * <p>The filtering operation returns all matching language tags. It is defined
 * in RFC 4647 as follows:
 * "In filtering, each language range represents the least specific language
 * tag (that is, the language tag with fewest number of subtags) that is an
 * acceptable match. All of the language tags in the matching set of tags will
 * have an equal or greater number of subtags than the language range. Every
 * non-wildcard subtag in the language range will appear in every one of the
 * matching language tags."
 *
 * <p>There are two types of filtering: filtering for basic language ranges
 * (called "basic filtering") and filtering for extended language ranges
 * (called "extended filtering"). They may return different results by what
 * kind of language ranges are included in the given Language Priority List.
 * {@link java.util.Locale.FilteringMode Locale.FilteringMode} is a parameter to specify how filtering should
 * be done.
 *
 * <h4>Lookup</h4>
 *
 * <p>The lookup operation returns the best matching language tags. It is
 * defined in RFC 4647 as follows:
 * "By contrast with filtering, each language range represents the most
 * specific tag that is an acceptable match.  The first matching tag found,
 * according to the user's priority, is considered the closest match and is the
 * item returned."
 *
 * <p>For example, if a Language Priority List consists of two language ranges,
 * {@code "zh-Hant-TW"} and {@code "en-US"}, in prioritized order, lookup
 * method progressively searches the language tags below in order to find the
 * best matching language tag.
 * <blockquote>
 * <pre>
 *    1. zh-Hant-TW
 *    2. zh-Hant
 *    3. zh
 *    4. en-US
 *    5. en
 * </pre>
 * </blockquote>
 * If there is a language tag which matches completely to a language range
 * above, the language tag is returned.
 *
 * <p>{@code "*"} is the special language range, and it is ignored in lookup.
 *
 * <p>If multiple language tags match as a result of the subtag {@code '*'}
 * included in a language range, the first matching language tag returned by
 * an {@link java.util.Iterator Iterator} over a {@link java.util.Collection Collection} of language tags is treated as
 * the best matching one.
 *
 * <h3>Use of Locale</h3>
 *
 * <p>Once you've obtained a {@code Locale} you can query it for information
 * about itself. Use {@code getCountry} to get the country (or region)
 * code and {@code getLanguage} to get the language code.
 * You can use {@code getDisplayCountry} to get the
 * name of the country suitable for displaying to the user. Similarly,
 * you can use {@code getDisplayLanguage} to get the name of
 * the language suitable for displaying to the user. Interestingly,
 * the {@code getDisplayXXX} methods are themselves locale-sensitive
 * and have two versions: one that uses the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale and one
 * that uses the locale specified as an argument.
 *
 * <p>The Java Platform provides a number of classes that perform locale-sensitive
 * operations. For example, the {@code NumberFormat} class formats
 * numbers, currency, and percentages in a locale-sensitive manner. Classes
 * such as {@code NumberFormat} have several convenience methods
 * for creating a default object of that type. For example, the
 * {@code NumberFormat} class provides these three convenience methods
 * for creating a default {@code NumberFormat} object:
 * {@snippet lang=java :
 *     NumberFormat.getInstance();
 *     NumberFormat.getCurrencyInstance();
 *     NumberFormat.getPercentInstance();
 * }
 * Each of these methods has two variants; one with an explicit locale
 * and one without; the latter uses the default
 * {@link java.util.Locale.Category#FORMAT FORMAT} locale:
 * {@snippet lang=java :
 *     NumberFormat.getInstance(myLocale);
 *     NumberFormat.getCurrencyInstance(myLocale);
 *     NumberFormat.getPercentInstance(myLocale);
 * }
 * A {@code Locale} is the mechanism for identifying the kind of object
 * ({@code NumberFormat}) that you would like to get. The locale is
 * <STRONG>just</STRONG> a mechanism for identifying objects,
 * <STRONG>not</STRONG> a container for the objects themselves.
 *
 * <h3>Compatibility</h3>
 *
 * <p>In order to maintain compatibility, Locale's
 * constructors retain their behavior prior to the Java Runtime
 * Environment version 1.7.  The same is largely true for the
 * {@code toString} method. Thus Locale objects can continue to
 * be used as they were. In particular, clients who parse the output
 * of toString into language, country, and variant fields can continue
 * to do so (although this is strongly discouraged), although the
 * variant field will have additional information in it if script or
 * extensions are present.
 *
 * <p>In addition, BCP 47 imposes syntax restrictions that are not
 * imposed by Locale's constructors. This means that conversions
 * between some Locales and BCP 47 language tags cannot be made without
 * losing information. Thus {@code toLanguageTag} cannot
 * represent the state of locales whose language, country, or variant
 * do not conform to BCP 47.
 *
 * <p>Because of these issues, it is recommended that clients migrate
 * away from constructing non-conforming locales and use the
 * {@code forLanguageTag} and {@code Locale.Builder} APIs instead.
 * Clients desiring a string representation of the complete locale can
 * then always rely on {@code toLanguageTag} for this purpose.
 *
 * <h4><a id="special_cases_constructor">Special cases</a></h4>
 *
 * <p>For compatibility reasons, two
 * non-conforming locales are treated as special cases.  These are
 * <b>{@code ja_JP_JP}</b> and <b>{@code th_TH_TH}</b>. These are ill-formed
 * in BCP 47 since the variants are too short. To ease migration to BCP 47,
 * these are treated specially during construction.  These two cases (and only
 * these) cause a constructor to generate an extension, all other values behave
 * exactly as they did prior to Java 7.
 *
 * <p>Java has used {@code ja_JP_JP} to represent Japanese as used in
 * Japan together with the Japanese Imperial calendar. This is now
 * representable using a Unicode locale extension, by specifying the
 * Unicode locale key {@code ca} (for "calendar") and type
 * {@code japanese}. When the Locale constructor is called with the
 * arguments "ja", "JP", "JP", the extension "u-ca-japanese" is
 * automatically added.
 *
 * <p>Java has used {@code th_TH_TH} to represent Thai as used in
 * Thailand together with Thai digits. This is also now representable using
 * a Unicode locale extension, by specifying the Unicode locale key
 * {@code nu} (for "number") and value {@code thai}. When the Locale
 * constructor is called with the arguments "th", "TH", "TH", the
 * extension "u-nu-thai" is automatically added.
 *
 * <h4>Serialization</h4>
 *
 * <p>During serialization, writeObject writes all fields to the output
 * stream, including extensions.
 *
 * <p>During deserialization, readResolve adds extensions as described
 * in {@linkplain ##special_cases_constructor Special Cases}, only
 * for the two cases th_TH_TH and ja_JP_JP.
 *
 * <h4><a id="legacy_language_codes">Legacy language codes</a></h4>
 *
 * <p>Locale's constructor has always converted three language codes to
 * their earlier, obsoleted forms: {@code he} maps to {@code iw},
 * {@code yi} maps to {@code ji}, and {@code id} maps to
 * {@code in}. For apps targeting and running on Android V and later, this is no longer the case.
 * Each language maps to its new form; {@code iw} maps to {@code he}, {@code ji}
 * maps to {@code yi}, and {@code in} maps to {@code id}.
 *
 * <p>The APIs added in 1.7 map between the old and new language codes,
 * maintaining the mapped codes internal to Locale (so that
 * {@code getLanguage} and {@code toString} reflect the mapped
 * code, which depends on the {@code java.locale.useOldISOCodes} system
 * property), but using the new codes in the BCP 47 language tag APIs (so
 * that {@code toLanguageTag} reflects the new one). This
 * preserves the equivalence between Locales no matter which code or
 * API is used to construct them. Java's default resource bundle
 * lookup mechanism also implements this mapping, so that resources
 * can be named using either convention, see {@link java.util.ResourceBundle.Control ResourceBundle.Control}.
 *
 * <h4>Three-letter language/country(region) codes</h4>
 *
 * <p>The Locale constructors have always specified that the language
 * and the country param be two characters in length, although in
 * practice they have accepted any length.  The specification has now
 * been relaxed to allow language codes of two to eight characters and
 * country (region) codes of two to three characters, and in
 * particular, three-letter language codes and three-digit region
 * codes as specified in the IANA Language Subtag Registry.  For
 * compatibility, the implementation still does not impose a length
 * constraint.
 *
 * <a name="locale_data"></a><h4>Locale data</h4>
 * <p>Note that locale data comes solely from ICU. User-supplied locale service providers (using
 * the {@code java.text.spi} or {@code java.util.spi} mechanisms) are not supported.
 *
 * <p>Here are the versions of ICU (and the corresponding CLDR and Unicode versions) used in
 * various Android releases:
 * <table BORDER="1" WIDTH="100%" CELLPADDING="3" CELLSPACING="0" SUMMARY="">
 * <tr><td>Android 1.5 (Cupcake)/Android 1.6 (Donut)/Android 2.0 (Eclair)</td>
 *     <td>ICU 3.8</td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-1-5">CLDR 1.5</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode5.0.0/">Unicode 5.0</a></td></tr>
 * <tr><td>Android 2.2 (Froyo)</td>
 *     <td>ICU 4.2</td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-1-7">CLDR 1.7</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode5.1.0/">Unicode 5.1</a></td></tr>
 * <tr><td>Android 2.3 (Gingerbread)/Android 3.0 (Honeycomb)</td>
 *     <td>ICU 4.4</td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-1-8">CLDR 1.8</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode5.2.0/">Unicode 5.2</a></td></tr>
 * <tr><td>Android 4.0 (Ice Cream Sandwich)</td>
 *     <td><a href="http://site.icu-project.org/download/46">ICU 4.6</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-1-9">CLDR 1.9</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode6.0.0/">Unicode 6.0</a></td></tr>
 * <tr><td>Android 4.1 (Jelly Bean)</td>
 *     <td><a href="http://site.icu-project.org/download/48">ICU 4.8</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-2-0">CLDR 2.0</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode6.0.0/">Unicode 6.0</a></td></tr>
 * <tr><td>Android 4.3 (Jelly Bean MR2)</td>
 *     <td><a href="http://site.icu-project.org/download/50">ICU 50</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-22-1">CLDR 22.1</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode6.2.0/">Unicode 6.2</a></td></tr>
 * <tr><td>Android 4.4 (KitKat)</td>
 *     <td><a href="http://site.icu-project.org/download/51">ICU 51</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-23">CLDR 23</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode6.2.0/">Unicode 6.2</a></td></tr>
 * <tr><td>Android 5.0 (Lollipop)</td>
 *     <td><a href="http://site.icu-project.org/download/53">ICU 53</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-25">CLDR 25</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode6.3.0/">Unicode 6.3</a></td></tr>
 * <tr><td>Android 6.0 (Marshmallow)</td>
 *     <td><a href="http://site.icu-project.org/download/55">ICU 55.1</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-27">CLDR 27.0.1</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode7.0.0/">Unicode 7.0</a></td></tr>
 * <tr><td>Android 7.0 (Nougat)</td>
 *     <td><a href="http://site.icu-project.org/download/56">ICU 56.1</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-28">CLDR 28</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode8.0.0/">Unicode 8.0</a></td></tr>
 * <tr><td>Android 8.0 (Oreo)</td>
 *     <td><a href="http://site.icu-project.org/download/58">ICU 58.2</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-30">CLDR 30.0.3</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode9.0.0/">Unicode 9.0</a></td></tr>
 * <tr><td>Android 9.0 (Pie)</td>
 *     <td><a href="http://site.icu-project.org/download/60">ICU 60.2</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-32">CLDR 32.0.1</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode10.0.0/">Unicode 10.0</a></td></tr>
 * <tr><td>Android 10.0 (Q)</td>
 *     <td><a href="http://site.icu-project.org/download/63">ICU 63.2</a></td>
 *     <td><a href="http://cldr.unicode.org/index/downloads/cldr-34">CLDR 34</a></td>
 *     <td><a href="http://www.unicode.org/versions/Unicode11.0.0/">Unicode 11.0</a></td></tr>
 * </table>
 *
 * <a name="default_locale"></a><h4>Be wary of the default locale</h3>
 * <p>Note that there are many convenience methods that automatically use the default locale, but
 * using them may lead to subtle bugs.
 *
 * <p>The default locale is appropriate for tasks that involve presenting data to the user. In
 * this case, you want to use the user's date/time formats, number
 * formats, rules for conversion to lowercase, and so on. In this case, it's safe to use the
 * convenience methods.
 *
 * <p>The default locale is <i>not</i> appropriate for machine-readable output. The best choice
 * there is usually {@code Locale.US}&nbsp;&ndash; this locale is guaranteed to be available on all
 * devices, and the fact that it has no surprising special cases and is frequently used (especially
 * for computer-computer communication) means that it tends to be the most efficient choice too.
 *
 * <p>A common mistake is to implicitly use the default locale when producing output meant to be
 * machine-readable. This tends to work on the developer's test devices (especially because so many
 * developers use en_US), but fails when run on a device whose user is in a more complex locale.
 *
 * <p>For example, if you're formatting integers some locales will use non-ASCII decimal
 * digits. As another example, if you're formatting floating-point numbers some locales will use
 * {@code ','} as the decimal point and {@code '.'} for digit grouping. That's correct for
 * human-readable output, but likely to cause problems if presented to another
 * computer ({@link java.lang.Double#parseDouble Double.parseDouble} can't parse such a number, for example).
 * You should also be wary of the {@link java.lang.String#toLowerCase String.toLowerCase} and
 * {@link java.lang.String#toUpperCase String.toUpperCase} overloads that don't take a {@code Locale}: in Turkey, for example,
 * the characters {@code 'i'} and {@code 'I'} won't be converted to {@code 'I'} and {@code 'i'}.
 * This is the correct behavior for Turkish text (such as user input), but inappropriate for, say,
 * HTTP headers.
 *
 * @spec https://www.rfc-editor.org/info/rfc4647
 *      RFC 4647: Matching of Language Tags
 * @spec https://www.rfc-editor.org/info/rfc5646
 *      RFC 5646: Tags for Identifying Languages
 * @see java.util.Locale.Builder
 * @see java.util.ResourceBundle
 * @see java.text.Format
 * @see java.text.NumberFormat
 * @see java.text.Collator
 * @author Mark Davis
 * @since 1.1
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class Locale implements java.lang.Cloneable, java.io.Serializable {

/**
 * Construct a locale from a language code.
 * This constructor normalizes the language value to lowercase.
 * @implNote
 * <ul>
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * <li>For backward compatibility reasons, this constructor does not make
 * any syntactic checks on the input.
 * </ul>
 *
 * @deprecated Locale constructors have been deprecated. See {@linkplain
 * ##ObtainingLocale Obtaining a Locale} for other options.
 *
 * @param language An ISO 639 alpha-2 or alpha-3 language code, or a language subtag
 * up to 8 characters in length.  See the {@code Locale} class description about
 * valid language values.
 * @throws    java.lang.NullPointerException thrown if argument is null.
 * @since 1.4
 */

@Deprecated
public Locale(@androidx.annotation.RecentlyNonNull java.lang.String language) { throw new RuntimeException("Stub!"); }

/**
 * Construct a locale from language and country.
 * This constructor normalizes the language value to lowercase and
 * the country value to uppercase.
 * @implNote
 * <ul>
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * <li>For backward compatibility reasons, this constructor does not make
 * any syntactic checks on the input.
 * </ul>
 *
 * @deprecated Locale constructors have been deprecated. See {@linkplain
 * ##ObtainingLocale Obtaining a Locale} for other options.
 *
 * @param language An ISO 639 alpha-2 or alpha-3 language code, or a language subtag
 * up to 8 characters in length.  See the {@code Locale} class description about
 * valid language values.
 * @param country An ISO 3166 alpha-2 country code or a UN M.49 numeric-3 area code.
 * See the {@code Locale} class description about valid country values.
 * @throws    java.lang.NullPointerException thrown if either argument is null.
 */

@Deprecated
public Locale(@androidx.annotation.RecentlyNonNull java.lang.String language, @androidx.annotation.RecentlyNonNull java.lang.String country) { throw new RuntimeException("Stub!"); }

/**
 * Construct a locale from language, country and variant.
 * This constructor normalizes the language value to lowercase and
 * the country value to uppercase.
 * @implNote
 * <ul>
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * <li>For backward compatibility reasons, this constructor does not make
 * any syntactic checks on the input.
 * <li>The two cases ("ja", "JP", "JP") and ("th", "TH", "TH") are handled specially,
 * see {@linkplain ##special_cases_constructor Special Cases} for more information.
 * </ul>
 *
 * @deprecated Locale constructors have been deprecated. See {@linkplain ##ObtainingLocale
 * Obtaining a Locale} for other options.
 *
 * @param language An ISO 639 alpha-2 or alpha-3 language code, or a language subtag
 * up to 8 characters in length.  See the {@code Locale} class description about
 * valid language values.
 * @param country An ISO 3166 alpha-2 country code or a UN M.49 numeric-3 area code.
 * See the {@code Locale} class description about valid country values.
 * @param variant Any arbitrary value used to indicate a variation of a {@code Locale}.
 * See the {@code Locale} class description for the details.
 * @throws    java.lang.NullPointerException thrown if any argument is null.
 */

@Deprecated
public Locale(@androidx.annotation.RecentlyNonNull java.lang.String language, @androidx.annotation.RecentlyNonNull java.lang.String country, @androidx.annotation.RecentlyNonNull java.lang.String variant) { throw new RuntimeException("Stub!"); }

/**
 * {@return a stream of installed locales}
 *
 * At a minimum, the returned stream must contain
 * a {@code Locale} instance equal to {@link java.util.Locale#US Locale.US}.
 *
 * @implNote Unlike {@code getAvailableLocales()}, this method does
 * not create a defensive copy of the Locale array.
 * @since 21
 */

@androidx.annotation.RecentlyNonNull
public static java.util.stream.Stream<java.util.Locale> availableLocales() { throw new RuntimeException("Stub!"); }

/**
 * Overrides Cloneable.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.Object clone() { throw new RuntimeException("Stub!"); }

/**
 * Returns true if this Locale is equal to another object.  A Locale is
 * deemed equal to another Locale with identical language, script, country,
 * variant and extensions, and unequal to all other objects.
 *
 * @return true if this Locale is equal to the specified object.
 */

public boolean equals(@androidx.annotation.RecentlyNullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of matching {@code Locale} instances using the filtering
 * mechanism defined in RFC 4647. This is equivalent to
 * {@link #filter(java.util.List,java.util.Collection,java.util.Locale.FilteringMode)} when {@code mode} is
 * {@link java.util.Locale.FilteringMode#AUTOSELECT_FILTERING FilteringMode.AUTOSELECT_FILTERING}.
 *
 * This filter operation on the given {@code locales} ensures that only
 * unique matching locale(s) are returned.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param locales {@code Locale} instances used for matching
 * @return a list of {@code Locale} instances for matching language tags
 *     sorted in descending order based on priority or weight, or an empty
 *     list if nothing matches. The list is modifiable.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code locales}
 *     is {@code null}
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.util.Locale> filter(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.util.Locale> locales) { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of matching {@code Locale} instances using the filtering
 * mechanism defined in RFC 4647.
 *
 * This filter operation on the given {@code locales} ensures that only
 * unique matching locale(s) are returned.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param locales {@code Locale} instances used for matching
 * @param mode filtering mode
 * @return a list of {@code Locale} instances for matching language tags
 *     sorted in descending order based on priority or weight, or an empty
 *     list if nothing matches. The list is modifiable.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code locales}
 *     is {@code null}
 * @throws java.lang.IllegalArgumentException if one or more extended language ranges
 *     are included in the given list when
 *     {@link java.util.Locale.FilteringMode#REJECT_EXTENDED_RANGES FilteringMode.REJECT_EXTENDED_RANGES} is specified
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.util.Locale> filter(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.util.Locale> locales, @androidx.annotation.RecentlyNonNull java.util.Locale.FilteringMode mode) { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of matching languages tags using the basic filtering
 * mechanism defined in RFC 4647. This is equivalent to
 * {@link #filterTags(java.util.List,java.util.Collection,java.util.Locale.FilteringMode)} when {@code mode}
 * is {@link java.util.Locale.FilteringMode#AUTOSELECT_FILTERING FilteringMode.AUTOSELECT_FILTERING}.
 *
 * This filter operation on the given {@code tags} ensures that only
 * unique matching tag(s) are returned with preserved case. In case of
 * duplicate matching tags with the case difference, the first matching
 * tag with preserved case is returned.
 * For example, "de-ch" is returned out of the duplicate matching tags
 * "de-ch" and "de-CH", if "de-ch" is checked first for matching in the
 * given {@code tags}. Note that if the given {@code tags} is an unordered
 * {@code Collection}, the returned matching tag out of duplicate tags is
 * subject to change, depending on the implementation of the
 * {@code Collection}.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param tags language tags
 * @return a list of matching language tags sorted in descending order
 *     based on priority or weight, or an empty list if nothing matches.
 *     The list is modifiable.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code tags} is
 *     {@code null}
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.lang.String> filterTags(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.lang.String> tags) { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of matching languages tags using the basic filtering
 * mechanism defined in RFC 4647.
 *
 * This filter operation on the given {@code tags} ensures that only
 * unique matching tag(s) are returned with preserved case. In case of
 * duplicate matching tags with the case difference, the first matching
 * tag with preserved case is returned.
 * For example, "de-ch" is returned out of the duplicate matching tags
 * "de-ch" and "de-CH", if "de-ch" is checked first for matching in the
 * given {@code tags}. Note that if the given {@code tags} is an unordered
 * {@code Collection}, the returned matching tag out of duplicate tags is
 * subject to change, depending on the implementation of the
 * {@code Collection}.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param tags language tags
 * @param mode filtering mode
 * @return a list of matching language tags sorted in descending order
 *     based on priority or weight, or an empty list if nothing matches.
 *     The list is modifiable.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code tags} is
 *     {@code null}
 * @throws java.lang.IllegalArgumentException if one or more extended language ranges
 *     are included in the given list when
 *     {@link java.util.Locale.FilteringMode#REJECT_EXTENDED_RANGES FilteringMode.REJECT_EXTENDED_RANGES} is specified
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.lang.String> filterTags(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.lang.String> tags, @androidx.annotation.RecentlyNonNull java.util.Locale.FilteringMode mode) { throw new RuntimeException("Stub!"); }

/**
 * Returns a locale for the specified IETF BCP 47 language tag string.
 *
 * <p>If the specified language tag contains any ill-formed subtags,
 * the first such subtag and all following subtags are ignored.  Compare
 * to {@link java.util.Locale.Builder#setLanguageTag Locale.Builder.setLanguageTag} which throws an exception
 * in this case.
 *
 * <p>The following <b>conversions</b> are performed:<ul>
 *
 * <li>The language code "und" is mapped to language "".
 *
 * <li>The language codes "iw", "ji", and "in" are mapped to "he",
 * "yi", and "id" respectively. (This is the same canonicalization
 * that's done in Locale's constructors.) See
 * {@linkplain ##legacy_language_codes Legacy language codes}
 * for more information.
 *
 * <li>The portion of a private use subtag prefixed by "lvariant",
 * if any, is removed and appended to the variant field in the
 * result locale (without case normalization).  If it is then
 * empty, the private use subtag is discarded:
 *
 * {@snippet lang=java :
 *     Locale loc;
 *     loc = Locale.forLanguageTag("en-US-x-lvariant-POSIX");
 *     loc.getVariant(); // returns "POSIX"
 *     loc.getExtension('x'); // returns null
 *
 *     loc = Locale.forLanguageTag("de-POSIX-x-URP-lvariant-Abc-Def");
 *     loc.getVariant(); // returns "POSIX_Abc_Def"
 *     loc.getExtension('x'); // returns "urp"
 * }
 *
 * <li>When the languageTag argument contains an extlang subtag,
 * the first such subtag is used as the language, and the primary
 * language subtag and other extlang subtags are ignored:
 *
 * {@snippet lang=java :
 *     Locale.forLanguageTag("ar-aao").getLanguage(); // returns "aao"
 *     Locale.forLanguageTag("en-abc-def-us").toString(); // returns "abc_US"
 * }
 *
 * <li>Case is normalized except for variant tags, which are left
 * unchanged.  Language is normalized to lower case, script to
 * title case, country to upper case, and extensions to lower
 * case.
 *
 * <li>If, after processing, the locale would exactly match either
 * ja_JP_JP or th_TH_TH with no extensions, the appropriate
 * extensions are added as though the constructor had been called:
 *
 * {@snippet lang=java :
 *    Locale.forLanguageTag("ja-JP-x-lvariant-JP").toLanguageTag();
 *    // returns "ja-JP-u-ca-japanese-x-lvariant-JP"
 *    Locale.forLanguageTag("th-TH-x-lvariant-TH").toLanguageTag();
 *    // returns "th-TH-u-nu-thai-x-lvariant-TH"
 * }</ul>
 *
 * <p id="legacy_tags">This implements the 'Language-Tag' production of BCP47, and
 * so supports legacy (regular and irregular, referred to as
 * "Type: grandfathered" in BCP47) as well as
 * private use language tags.  Stand alone private use tags are
 * represented as empty language and extension 'x-whatever',
 * and legacy tags are converted to their canonical replacements
 * where they exist.
 *
 * <p>Legacy tags with canonical replacements are as follows:
 *
 * <table class="striped">
 * <caption style="display:none">Legacy tags with canonical replacements</caption>
 * <thead style="text-align:center">
 * <tr><th scope="col" style="padding: 0 2px">legacy tag</th><th scope="col" style="padding: 0 2px">modern replacement</th></tr>
 * </thead>
 * <tbody style="text-align:center">
 * <tr><th scope="row">art-lojban</th><td>jbo</td></tr>
 * <tr><th scope="row">i-ami</th><td>ami</td></tr>
 * <tr><th scope="row">i-bnn</th><td>bnn</td></tr>
 * <tr><th scope="row">i-hak</th><td>hak</td></tr>
 * <tr><th scope="row">i-klingon</th><td>tlh</td></tr>
 * <tr><th scope="row">i-lux</th><td>lb</td></tr>
 * <tr><th scope="row">i-navajo</th><td>nv</td></tr>
 * <tr><th scope="row">i-pwn</th><td>pwn</td></tr>
 * <tr><th scope="row">i-tao</th><td>tao</td></tr>
 * <tr><th scope="row">i-tay</th><td>tay</td></tr>
 * <tr><th scope="row">i-tsu</th><td>tsu</td></tr>
 * <tr><th scope="row">no-bok</th><td>nb</td></tr>
 * <tr><th scope="row">no-nyn</th><td>nn</td></tr>
 * <tr><th scope="row">sgn-BE-FR</th><td>sfb</td></tr>
 * <tr><th scope="row">sgn-BE-NL</th><td>vgt</td></tr>
 * <tr><th scope="row">sgn-CH-DE</th><td>sgg</td></tr>
 * <tr><th scope="row">zh-guoyu</th><td>cmn</td></tr>
 * <tr><th scope="row">zh-hakka</th><td>hak</td></tr>
 * <tr><th scope="row">zh-min-nan</th><td>nan</td></tr>
 * <tr><th scope="row">zh-xiang</th><td>hsn</td></tr>
 * </tbody>
 * </table>
 *
 * <p>Legacy tags with no modern replacement will be
 * converted as follows:
 *
 * <table class="striped">
 * <caption style="display:none">Legacy tags with no modern replacement</caption>
 * <thead style="text-align:center">
 * <tr><th scope="col" style="padding: 0 2px">legacy tag</th><th scope="col" style="padding: 0 2px">converts to</th></tr>
 * </thead>
 * <tbody style="text-align:center">
 * <tr><th scope="row">cel-gaulish</th><td>xtg-x-cel-gaulish</td></tr>
 * <tr><th scope="row">en-GB-oed</th><td>en-GB-x-oed</td></tr>
 * <tr><th scope="row">i-default</th><td>en-x-i-default</td></tr>
 * <tr><th scope="row">i-enochian</th><td>und-x-i-enochian</td></tr>
 * <tr><th scope="row">i-mingo</th><td>see-x-i-mingo</td></tr>
 * <tr><th scope="row">zh-min</th><td>nan-x-zh-min</td></tr>
 * </tbody>
 * </table>
 *
 * <p>For a list of all legacy tags, see the
 * IANA Language Subtag Registry (search for "Type: grandfathered").
 *
 * <p><b>Note</b>: there is no guarantee that {@code toLanguageTag}
 * and {@code forLanguageTag} will round-trip.
 *
 * @param languageTag the language tag
 * @return The locale that best represents the language tag.
 * @throws java.lang.NullPointerException if {@code languageTag} is {@code null}
 * @see #toLanguageTag()
 * @see java.util.Locale.Builder#setLanguageTag(String)
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale forLanguageTag(@androidx.annotation.RecentlyNonNull java.lang.String languageTag) { throw new RuntimeException("Stub!"); }

/**
 * Returns an array of all installed locales.
 *
 * @return An array of installed locales.
 *
 * At a minimum, the returned array must contain
 * a {@code Locale} instance equal to {@link java.util.Locale#US Locale.US}.
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale[] getAvailableLocales() { throw new RuntimeException("Stub!"); }

/**
 * Returns the country/region code for this locale, which should
 * either be the empty string, an uppercase ISO 3166 2-letter code,
 * or a UN M.49 3-digit code.
 *
 * @return The country/region code, or the empty string if none is defined.
 * @see #getDisplayCountry
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getCountry() { throw new RuntimeException("Stub!"); }

/**
 * Gets the current value of the default locale for this instance
 * of the Java Virtual Machine.
 * <p>
 * The Java Virtual Machine sets the default locale during startup
 * based on the host environment. It is used by many locale-sensitive
 * methods if no locale is explicitly specified.
 * It can be changed using the
 * {@link #setDefault(java.util.Locale) setDefault} method.
 *
 * @return the default locale for this instance of the Java Virtual Machine
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale getDefault() { throw new RuntimeException("Stub!"); }

/**
 * Gets the current value of the default locale for the specified Category
 * for this instance of the Java Virtual Machine.
 * <p>
 * The Java Virtual Machine sets the default locale during startup based
 * on the host environment. It is used by many locale-sensitive methods
 * if no locale is explicitly specified. It can be changed using the
 * setDefault(Locale.Category, Locale) method.
 *
 * @param category the specified category to get the default locale
 * @throws java.lang.NullPointerException if category is null
 * @return the default locale for the specified Category for this instance
 *     of the Java Virtual Machine
 * @see #setDefault(Locale.Category, Locale)
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale getDefault(@androidx.annotation.RecentlyNonNull java.util.Locale.Category category) { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's country that is appropriate for display to the
 * user.
 * If possible, the name returned will be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale.
 * For example, if the locale is fr_FR and the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale
 * is en_US, getDisplayCountry() will return "France"; if the locale is en_US and
 * the default {@link java.util.Locale.Category#DISPLAY DISPLAY} locale is fr_FR,
 * getDisplayCountry() will return "Etats-Unis".
 * If the name returned cannot be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale,
 * (say, we don't have a Japanese name for Croatia),
 * this function falls back on the English name, and uses the ISO code as a last-resort
 * value.  If the locale doesn't specify a country, this function returns the empty string.
 *
 * @return The name of the country appropriate to the locale.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayCountry() { throw new RuntimeException("Stub!"); }

/**
 * Returns the name of this locale's country, localized to {@code locale}.
 * Returns the empty string if this locale does not correspond to a specific
 * country.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayCountry(@androidx.annotation.RecentlyNonNull java.util.Locale locale) { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's language that is appropriate for display to the
 * user.
 * If possible, the name returned will be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale.
 * For example, if the locale is fr_FR and the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale
 * is en_US, getDisplayLanguage() will return "French"; if the locale is en_US and
 * the default {@link java.util.Locale.Category#DISPLAY DISPLAY} locale is fr_FR,
 * getDisplayLanguage() will return "anglais".
 * If the name returned cannot be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale,
 * (say, we don't have a Japanese name for Croatian),
 * this function falls back on the English name, and uses the ISO code as a last-resort
 * value.  If the locale doesn't specify a language, this function returns the empty string.
 *
 * @return The name of the display language.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayLanguage() { throw new RuntimeException("Stub!"); }

/**
 * Returns the name of this locale's language, localized to {@code locale}.
 * If the language name is unknown, the language code is returned.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayLanguage(@androidx.annotation.RecentlyNonNull java.util.Locale locale) { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale that is appropriate for display to the
 * user. This will be the values returned by getDisplayLanguage(),
 * getDisplayScript(), getDisplayCountry(), getDisplayVariant() and
 * optional {@linkplain ##def_locale_extension Unicode extensions}
 * assembled into a single string. The non-empty values are used in order, with
 * the second and subsequent names in parentheses.  For example:
 * <blockquote>
 * language (script, country, variant(, extension)*)<br>
 * language (country(, extension)*)<br>
 * language (variant(, extension)*)<br>
 * script (country(, extension)*)<br>
 * country (extension)*<br>
 * </blockquote>
 * depending on which fields are specified in the locale. The field
 * separator in the above parentheses, denoted as a comma character, may
 * be localized depending on the locale. If the language, script, country,
 * and variant fields are all empty, this function returns the empty string.
 *
 * @return The name of the locale appropriate to display.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayName() { throw new RuntimeException("Stub!"); }

/**
 * Returns this locale's language name, country name, and variant, localized
 * to {@code locale}. The exact output form depends on whether this locale
 * corresponds to a specific language, script, country and variant.
 *
 * <p>For example:
 * <ul>
 * <li>{@code new Locale("en").getDisplayName(Locale.US)} -> {@code English}
 * <li>{@code new Locale("en", "US").getDisplayName(Locale.US)} -> {@code English (United States)}
 * <li>{@code new Locale("en", "US", "POSIX").getDisplayName(Locale.US)} -> {@code English (United States,Computer)}
 * <li>{@code Locale.forLanguageTag("zh-Hant-CN").getDisplayName(Locale.US)} -> {@code Chinese (Traditional Han,China)}
 * <li>{@code new Locale("en").getDisplayName(Locale.FRANCE)} -> {@code anglais}
 * <li>{@code new Locale("en", "US").getDisplayName(Locale.FRANCE)} -> {@code anglais (États-Unis)}
 * <li>{@code new Locale("en", "US", "POSIX").getDisplayName(Locale.FRANCE)} -> {@code anglais (États-Unis,informatique)}.
 * </ul>
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayName(@androidx.annotation.RecentlyNonNull java.util.Locale locale) { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's script that is appropriate for display to
 * the user. If possible, the name will be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale.  Returns
 * the empty string if this locale doesn't specify a script code.
 *
 * @return the display name of the script code for the current default
 *     {@link java.util.Locale.Category#DISPLAY DISPLAY} locale
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayScript() { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's script that is appropriate
 * for display to the user. If possible, the name will be
 * localized for the given locale. Returns the empty string if
 * this locale doesn't specify a script code.
 *
 * @param inLocale The locale for which to retrieve the display script.
 * @return the display name of the script code for the current default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale
 * @throws java.lang.NullPointerException if {@code inLocale} is {@code null}
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayScript(@androidx.annotation.RecentlyNonNull java.util.Locale inLocale) { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's variant code that is appropriate for display to the
 * user.  If possible, the name will be localized for the default
 * {@link java.util.Locale.Category#DISPLAY DISPLAY} locale.  If the locale
 * doesn't specify a variant code, this function returns the empty string.
 *
 * @return The name of the display variant code appropriate to the locale.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayVariant() { throw new RuntimeException("Stub!"); }

/**
 * Returns a name for the locale's variant code that is appropriate for display to the
 * user.  If possible, the name will be localized for inLocale.  If the locale
 * doesn't specify a variant code, this function returns the empty string.
 *
 * @param inLocale The locale for which to retrieve the display variant code.
 * @return The name of the display variant code appropriate to the given locale.
 * @throws    java.lang.NullPointerException if {@code inLocale} is {@code null}
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getDisplayVariant(@androidx.annotation.RecentlyNonNull java.util.Locale inLocale) { throw new RuntimeException("Stub!"); }

/**
 * Returns the extension (or private use) value associated with
 * the specified key, or null if there is no extension
 * associated with the key. To be well-formed, the key must be one
 * of {@code [0-9A-Za-z]}. Keys are case-insensitive, so
 * for example 'z' and 'Z' represent the same extension.
 *
 * @param key the extension key
 * @return The extension, or null if this locale defines no
 * extension for the specified key.
 * @throws java.lang.IllegalArgumentException if key is not well-formed
 * @see #PRIVATE_USE_EXTENSION
 * @see #UNICODE_LOCALE_EXTENSION
 * @since 1.7
 */

@androidx.annotation.RecentlyNullable
public java.lang.String getExtension(char key) { throw new RuntimeException("Stub!"); }

/**
 * Returns the set of extension keys associated with this locale, or the
 * empty set if it has no extensions. The returned set is unmodifiable.
 * The keys will all be lower-case.
 *
 * @return The set of extension keys, or the empty set if this locale has
 * no extensions.
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.util.Set<java.lang.Character> getExtensionKeys() { throw new RuntimeException("Stub!"); }

/**
 * {@return a three-letter abbreviation of this locale's country}
 *
 * If the country matches an ISO 3166-1 alpha-2 code, the
 * corresponding ISO 3166-1 alpha-3 uppercase code is returned.
 * If the locale doesn't specify a country, this will be the empty
 * string.
 *
 * <p>The ISO 3166-1 codes can be found on-line.
 *
 * @throws    java.util.MissingResourceException Throws MissingResourceException if the
 * three-letter country abbreviation is not available for this locale.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getISO3Country() throws java.util.MissingResourceException { throw new RuntimeException("Stub!"); }

/**
 * {@return a three-letter abbreviation of this locale's language}
 *
 * If the language matches an ISO 639-1 two-letter code, the
 * corresponding ISO 639-2/T three-letter lowercase code is
 * returned.  The ISO 639-2 language codes can be found on-line,
 * see "Codes for the Representation of Names of Languages Part 2:
 * Alpha-3 Code".  If the locale specifies a three-letter
 * language, the language is returned as is.  If the locale does
 * not specify a language the empty string is returned.
 *
 * @throws    java.util.MissingResourceException Throws MissingResourceException if
 * three-letter language abbreviation is not available for this locale.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getISO3Language() throws java.util.MissingResourceException { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of all 2-letter country codes defined in ISO 3166.
 * Can be used to obtain Locales.
 * This method is equivalent to {@link #getISOCountries(java.util.Locale.IsoCountryCode)}
 * with {@code type}  {@link java.util.Locale.IsoCountryCode#PART1_ALPHA2 IsoCountryCode.PART1_ALPHA2}.
 * <p>
 * <b>Note:</b> The {@code Locale} class also supports other codes for
 * country (region), such as 3-letter numeric UN M.49 area codes.
 * Therefore, the list returned by this method does not contain ALL valid
 * codes that can be used to obtain Locales.
 * <p>
 * Note that this method does not return obsolete 2-letter country codes.
 * ISO3166-3 codes which designate country codes for those obsolete codes,
 * can be retrieved from {@link #getISOCountries(java.util.Locale.IsoCountryCode)} with
 * {@code type}  {@link java.util.Locale.IsoCountryCode#PART3 IsoCountryCode.PART3}.
 * @return An array of ISO 3166 two-letter country codes.
 */

@androidx.annotation.RecentlyNonNull
public static java.lang.String[] getISOCountries() { throw new RuntimeException("Stub!"); }

/**
 * {@return a {@code Set} of ISO3166 country codes for the specified type}
 *
 * @param type {@link java.util.Locale.IsoCountryCode Locale.IsoCountryCode} specified ISO code type.
 * @see java.util.Locale.IsoCountryCode
 * @throws java.lang.NullPointerException if type is null
 * @since 9
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Set<java.lang.String> getISOCountries(@androidx.annotation.RecentlyNonNull java.util.Locale.IsoCountryCode type) { throw new RuntimeException("Stub!"); }

/**
 * Returns a list of all 2-letter language codes and some of 3-letter codes
 * defined in ISO 639. Can be used to obtain Locales.
 * <p>
 * <b>Note:</b>
 * <ul>
 * <li>ISO 639 is not a stable standard&mdash; some languages' codes have changed.
 * The list this function returns includes both the new and the old codes for the
 * languages whose codes have changed.
 * <li>The {@code Locale} class also supports language codes up to
 * 8 characters in length.  Therefore, the list returned by this method does
 * not contain ALL valid codes that can be used to obtain Locales.
 * </ul>
 *
 * @return An array of ISO 639 language codes.
 */

@androidx.annotation.RecentlyNonNull
public static java.lang.String[] getISOLanguages() { throw new RuntimeException("Stub!"); }

/**
 * Returns the language code of this Locale.
 *
 * @implNote This method returns the new forms for the obsolete ISO 639
 * codes ("iw", "ji", and "in"). See {@linkplain ##legacy_language_codes
 * Legacy language codes} for more information.
 *
 * @return The language code, or the empty string if none is defined.
 * @see #getDisplayLanguage
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getLanguage() { throw new RuntimeException("Stub!"); }

/**
 * Returns the script for this locale, which should
 * either be the empty string or an ISO 15924 4-letter script
 * code. The first letter is uppercase and the rest are
 * lowercase, for example, 'Latn', 'Cyrl'.
 *
 * @return The script code, or the empty string if none is defined.
 * @see #getDisplayScript
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getScript() { throw new RuntimeException("Stub!"); }

/**
 * Returns the set of unicode locale attributes associated with
 * this locale, or the empty set if it has no attributes. The
 * returned set is unmodifiable.
 *
 * @return The set of attributes.
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.util.Set<java.lang.String> getUnicodeLocaleAttributes() { throw new RuntimeException("Stub!"); }

/**
 * Returns the set of Unicode locale keys defined by this locale, or the empty set if
 * this locale has none.  The returned set is immutable.  Keys are all lower case.
 *
 * @return The set of Unicode locale keys, or the empty set if this locale has
 * no Unicode locale keywords.
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.util.Set<java.lang.String> getUnicodeLocaleKeys() { throw new RuntimeException("Stub!"); }

/**
 * Returns the Unicode locale type associated with the specified Unicode locale key
 * for this locale. Returns the empty string for keys that are defined with no type.
 * Returns null if the key is not defined. Keys are case-insensitive. The key must
 * be two alphanumeric characters ([0-9a-zA-Z]), or an IllegalArgumentException is
 * thrown.
 *
 * @param key the Unicode locale key
 * @return The Unicode locale type associated with the key, or null if the
 * locale does not define the key.
 * @throws java.lang.IllegalArgumentException if the key is not well-formed
 * @throws java.lang.NullPointerException if {@code key} is null
 * @since 1.7
 */

@androidx.annotation.RecentlyNullable
public java.lang.String getUnicodeLocaleType(@androidx.annotation.RecentlyNonNull java.lang.String key) { throw new RuntimeException("Stub!"); }

/**
 * Returns the variant code for this locale.
 *
 * @return The variant code, or the empty string if none is defined.
 * @see #getDisplayVariant
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getVariant() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if this {@code Locale} has any {@linkplain ##def_extensions
 * extensions}.
 *
 * @return {@code true} if this {@code Locale} has any extensions
 * @since 1.8
 */

public boolean hasExtensions() { throw new RuntimeException("Stub!"); }

/**
 * Override hashCode.
 * Since Locales are often used in hashtables, caches the value
 * for speed.
 */

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * Returns a {@code Locale} instance for the best-matching language
 * tag using the lookup mechanism defined in RFC 4647.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param locales {@code Locale} instances used for matching
 * @return the best matching {@code Locale} instance chosen based on
 *     priority or weight, or {@code null} if nothing matches.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code locales} is
 *     {@code null}
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNullable
public static java.util.Locale lookup(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.util.Locale> locales) { throw new RuntimeException("Stub!"); }

/**
 * Returns the best-matching language tag using the lookup mechanism
 * defined in RFC 4647.
 *
 * This lookup operation on the given {@code tags} ensures that the
 * first matching tag with preserved case is returned.
 *
 * @param priorityList user's Language Priority List in which each language
 *     tag is sorted in descending order based on priority or weight
 * @param tags language tags used for matching
 * @return the best matching language tag chosen based on priority or
 *     weight, or {@code null} if nothing matches.
 * @throws java.lang.NullPointerException if {@code priorityList} or {@code tags} is
 *     {@code null}
 *
 * @since 1.8
 */

@androidx.annotation.RecentlyNullable
public static java.lang.String lookupTag(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Collection<java.lang.String> tags) { throw new RuntimeException("Stub!"); }

/**
 * Obtains a locale from a language code.
 * This method normalizes the language value to lowercase.
 * @implNote
 * <ul>
 * <li>This method does not make any syntactic checks on the input.
 * Use {@link java.util.Locale.Builder Locale.Builder} for full syntactic checks with BCP47.
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * </ul>
 *
 * @param language A language code. See the {@code Locale} class description of
 * {@linkplain ##def_language language} values.
 * @throws    java.lang.NullPointerException thrown if argument is null.
 * @return A {@code Locale} object
 * @since 19
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale of(@androidx.annotation.RecentlyNonNull java.lang.String language) { throw new RuntimeException("Stub!"); }

/**
 * Obtains a locale from language and country.
 * This method normalizes the language value to lowercase and
 * the country value to uppercase.
 * @implNote
 * <ul>
 * <li>This method does not make any syntactic checks on the input.
 * Use {@link java.util.Locale.Builder Locale.Builder} for full syntactic checks with BCP47.
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * </ul>
 *
 * @param language A language code. See the {@code Locale} class description of
 * {@linkplain ##def_language language} values.
 * @param country A country code. See the {@code Locale} class description of
 * {@linkplain ##def_region country} values.
 * @throws    java.lang.NullPointerException thrown if either argument is null.
 * @return A {@code Locale} object
 * @since 19
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale of(@androidx.annotation.RecentlyNonNull java.lang.String language, @androidx.annotation.RecentlyNonNull java.lang.String country) { throw new RuntimeException("Stub!"); }

/**
 * Obtains a locale from language, country and variant.
 * This method normalizes the language value to lowercase and
 * the country value to uppercase.
 * @implNote
 * <ul>
 * <li>This method does not make any syntactic checks on the input.
 * Use {@link java.util.Locale.Builder Locale.Builder} for full syntactic checks with BCP47.
 * <li>The two cases ("ja", "JP", "JP") and ("th", "TH", "TH") are handled specially,
 * see {@linkplain ##special_cases_constructor Special Cases} for more information.
 * <li>Obsolete ISO 639 codes ("iw", "ji", and "in") are mapped to
 * their current forms. See {@linkplain ##legacy_language_codes Legacy language
 * codes} for more information.
 * </ul>
 *
 * @param language A language code. See the {@code Locale} class description of
 * {@linkplain ##def_language language} values.
 * @param country A country code. See the {@code Locale} class description of
 * {@linkplain ##def_region country} values.
 * @param variant Any arbitrary value used to indicate a variation of a {@code Locale}.
 * See the {@code Locale} class description of {@linkplain ##def_variant
 * variant} values.
 * @throws    java.lang.NullPointerException thrown if any argument is null.
 * @return A {@code Locale} object
 * @since 19
 */

@androidx.annotation.RecentlyNonNull
public static java.util.Locale of(@androidx.annotation.RecentlyNonNull java.lang.String language, @androidx.annotation.RecentlyNonNull java.lang.String country, @androidx.annotation.RecentlyNonNull java.lang.String variant) { throw new RuntimeException("Stub!"); }

/**
 * Sets the default locale for this instance of the Java Virtual Machine.
 * This does not affect the host locale.
 * <p>
 * If there is a security manager, its {@code checkPermission}
 * method is called with a {@code PropertyPermission("user.language", "write")}
 * permission before the default locale is changed.
 * <p>
 * The Java Virtual Machine sets the default locale during startup
 * based on the host environment. It is used by many locale-sensitive
 * methods if no locale is explicitly specified.
 * <p>
 * Since changing the default locale may affect many different areas
 * of functionality, this method should only be used if the caller
 * is prepared to reinitialize locale-sensitive code running
 * within the same Java Virtual Machine.
 * <p>
 * By setting the default locale with this method, all of the default
 * locales for each Category are also set to the specified default locale.
 *
 * @throws java.lang.SecurityException
 *        if a security manager exists and its
 *        {@code checkPermission} method doesn't allow the operation.
 * @throws java.lang.NullPointerException if {@code newLocale} is null
 * @param newLocale the new default locale
 * @see SecurityManager#checkPermission
 * @see java.util.PropertyPermission
 */

public static synchronized void setDefault(@androidx.annotation.RecentlyNonNull java.util.Locale newLocale) { throw new RuntimeException("Stub!"); }

/**
 * Sets the default locale for the specified Category for this instance
 * of the Java Virtual Machine. This does not affect the host locale.
 * <p>
 * If there is a security manager, its checkPermission method is called
 * with a PropertyPermission("user.language", "write") permission before
 * the default locale is changed.
 * <p>
 * The Java Virtual Machine sets the default locale during startup based
 * on the host environment. It is used by many locale-sensitive methods
 * if no locale is explicitly specified.
 * <p>
 * Since changing the default locale may affect many different areas of
 * functionality, this method should only be used if the caller is
 * prepared to reinitialize locale-sensitive code running within the
 * same Java Virtual Machine.
 *
 * @param category the specified category to set the default locale
 * @param newLocale the new default locale
 * @throws java.lang.SecurityException if a security manager exists and its
 *     checkPermission method doesn't allow the operation.
 * @throws java.lang.NullPointerException if category and/or newLocale is null
 * @see java.lang.SecurityManager#checkPermission(java.security.Permission)
 * @see java.util.PropertyPermission
 * @see #getDefault(Locale.Category)
 * @since 1.7
 */

public static synchronized void setDefault(@androidx.annotation.RecentlyNonNull java.util.Locale.Category category, @androidx.annotation.RecentlyNonNull java.util.Locale newLocale) { throw new RuntimeException("Stub!"); }

/**
 * Returns a copy of this {@code Locale} with no {@linkplain ##def_extensions
 * extensions}. If this {@code Locale} has no extensions, this {@code Locale}
 * is returned.
 *
 * @return a copy of this {@code Locale} with no extensions, or {@code this}
 *         if {@code this} has no extensions
 * @since 1.8
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale stripExtensions() { throw new RuntimeException("Stub!"); }

/**
 * Returns a well-formed IETF BCP 47 language tag representing
 * this locale.
 *
 * <p>If this {@code Locale} has a language, country, or
 * variant that does not satisfy the IETF BCP 47 language tag
 * syntax requirements, this method handles these fields as
 * described below:
 *
 * <p><b>Language:</b> If language is empty, or not
 * {@linkplain ##def_language well-formed} (for example "a" or
 * "e2"), it will be emitted as "und" (Undetermined).
 *
 * <p><b>Country:</b> If country is not {@linkplain ##def_region well-formed}
 * (for example "12" or "USA"), it will be omitted.
 *
 * <p><b>Variant:</b> If variant <b>is</b> {@linkplain ##def_variant
 * well-formed}, each sub-segment
 * (delimited by '-' or '_') is emitted as a subtag.  Otherwise:
 * <ul>
 *
 * <li>if all sub-segments match <code>[0-9a-zA-Z]{1,8}</code>
 * (for example "WIN" or "Oracle_JDK_Standard_Edition"), the first
 * ill-formed sub-segment and all following will be appended to
 * the private use subtag.  The first appended subtag will be
 * "lvariant", followed by the sub-segments in order, separated by
 * hyphen. For example, "x-lvariant-WIN",
 * "Oracle-x-lvariant-JDK-Standard-Edition".
 *
 * <li>if any sub-segment does not match
 * <code>[0-9a-zA-Z]{1,8}</code>, the variant will be truncated
 * and the problematic sub-segment and all following sub-segments
 * will be omitted.  If the remainder is non-empty, it will be
 * emitted as a private use subtag as above (even if the remainder
 * turns out to be well-formed).  For example,
 * "Solaris_isjustthecoolestthing" is emitted as
 * "x-lvariant-Solaris", not as "solaris".</li></ul>
 *
 * <p><b>Special Conversions:</b> Java supports some old locale
 * representations, including deprecated ISO language codes,
 * for compatibility. This method performs the following
 * conversions:
 * <ul>
 *
 * <li>Deprecated ISO language codes "iw", "ji", and "in" are
 * converted to "he", "yi", and "id", respectively.
 *
 * <li>A locale with language "no", country "NO", and variant
 * "NY", representing Norwegian Nynorsk (Norway), is converted
 * to a language tag "nn-NO".</li></ul>
 *
 * <p><b>Note:</b> Although the language tag obtained by this
 * method is well-formed (satisfies the syntax requirements
 * defined by the IETF BCP 47 specification), it is not
 * necessarily a valid BCP 47 language tag.  For example,
 * {@snippet lang=java :
 *   Locale.forLanguageTag("xx-YY").toLanguageTag();
 * }
 *
 * will return "xx-YY", but the language subtag "xx" and the
 * region subtag "YY" are invalid because they are not registered
 * in the IANA Language Subtag Registry.
 *
 * @return a BCP47 language tag representing the locale
 * @see #forLanguageTag(String)
 * @since 1.7
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String toLanguageTag() { throw new RuntimeException("Stub!"); }

/**
 * Returns a string representation of this {@code Locale}
 * object, consisting of language, country, variant, script,
 * and extensions as below:
 * <blockquote>
 * language + "_" + country + "_" + (variant + "_#" | "#") + script + "_" + extensions
 * </blockquote>
 *
 * Language is always lower case, country is always upper case, script is always title
 * case, and extensions are always lower case.  Extensions and private use subtags
 * will be in canonical order as explained in {@link #toLanguageTag}.
 *
 * <p>When the locale has neither script nor extensions, the result is the same as in
 * Java 6 and prior.
 *
 * <p>If both the language and country fields are missing, this function will return
 * the empty string, even if the variant, script, or extensions field is present (you
 * can't have a locale with just a variant, the variant must accompany a well-formed
 * language or country code).
 *
 * <p>If script or extensions are present and variant is missing, no underscore is
 * added before the "#".
 *
 * <p>This behavior is designed to support debugging and to be compatible with
 * previous uses of {@code toString} that expected language, country, and variant
 * fields only.  To represent a Locale as a String for interchange purposes, use
 * {@link #toLanguageTag}.
 *
 * <p>Examples: <ul>
 * <li>{@code en}</li>
 * <li>{@code de_DE}</li>
 * <li>{@code _GB}</li>
 * <li>{@code en_US_WIN}</li>
 * <li>{@code de__POSIX}</li>
 * <li>{@code zh_CN_#Hans}</li>
 * <li>{@code zh_TW_#Hant_x-java}</li>
 * <li>{@code th_TH_TH_#u-nu-thai}</li></ul>
 *
 * @return A string representation of the Locale, for debugging.
 * @see #getDisplayName
 * @see #toLanguageTag
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale CANADA;
static { CANADA = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale CANADA_FRENCH;
static { CANADA_FRENCH = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale CHINA;
static { CHINA = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale CHINESE;
static { CHINESE = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale ENGLISH;
static { ENGLISH = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale FRANCE;
static { FRANCE = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale FRENCH;
static { FRENCH = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale GERMAN;
static { GERMAN = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale GERMANY;
static { GERMANY = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale ITALIAN;
static { ITALIAN = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale ITALY;
static { ITALY = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale JAPAN;
static { JAPAN = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale JAPANESE;
static { JAPANESE = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale KOREA;
static { KOREA = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale KOREAN;
static { KOREAN = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale PRC;
static { PRC = null; }

/**
 * The key for the private use extension ('x').
 *
 * @see #getExtension(char)
 * @see java.util.Locale.Builder#setExtension(char, String)
 * @since 1.7
 */

public static final char PRIVATE_USE_EXTENSION = 120; // 0x0078 'x'

/**
 * Useful constant for the root locale.  The root locale is the locale whose
 * language, country, and variant are empty ("") strings.  This is regarded
 * as the base locale of all locales, and is used as the language/country
 * neutral locale for the locale sensitive operations.
 *
 * @since 1.6
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale ROOT;
static { ROOT = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale SIMPLIFIED_CHINESE;
static { SIMPLIFIED_CHINESE = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale TAIWAN;
static { TAIWAN = null; }

/** Useful constant for language.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale TRADITIONAL_CHINESE;
static { TRADITIONAL_CHINESE = null; }

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale UK;
static { UK = null; }

/**
 * The key for Unicode locale extension ('u').
 *
 * @see #getExtension(char)
 * @see java.util.Locale.Builder#setExtension(char, String)
 * @since 1.7
 */

public static final char UNICODE_LOCALE_EXTENSION = 117; // 0x0075 'u'

/** Useful constant for country.
 */

@androidx.annotation.RecentlyNonNull public static final java.util.Locale US;
static { US = null; }
/**
 * {@code Builder} is used to build instances of {@code Locale}
 * from values configured by the setters.  Unlike the {@code Locale}
 * constructors or {@code Locale.of()} factory methods,
 * the {@code Builder} checks if a value configured by a
 * setter satisfies the syntax requirements defined by the {@code Locale}
 * class.  A {@code Locale} object obtained from a {@code Builder} is
 * well-formed and can be transformed to a well-formed IETF BCP 47 language tag
 * without losing information.
 *
 * @implNote
 * The {@code Locale} class does not provide any
 * syntactic restrictions on variant, while BCP 47 requires each variant
 * subtag to be 5 to 8 alphanumerics or a single numeric followed by 3
 * alphanumerics.  The method {@code setVariant} throws
 * {@code IllformedLocaleException} for a variant that does not satisfy
 * this restriction. If it is necessary to support such a variant, use
 * {@link java.util.Locale#of(java.lang.String,java.lang.String,java.lang.String) Locale.of(String, String, String)}.  However, keep in mind that a {@code Locale}
 * object obtained this way might lose the variant information when
 * transformed to a BCP 47 language tag.
 *
 * <p>The following example shows how to obtain a {@code Locale} object
 * using a {@code Builder}.
 * {@snippet lang=java :
 * Locale aLocale = new Locale.Builder().setLanguage("sr").setScript("Latn").setRegion("RS").build();
 * }
 *
 * <p>Builders can be reused; {@code clear()} resets all
 * fields to their default values.
 *
 * @see java.util.Locale#forLanguageTag
 * @see java.util.Locale#of(String, String, String)
 * @since 1.7
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class Builder {

/**
 * Constructs an empty Builder. The default value of all
 * fields, extensions, and private use information is the
 * empty string.
 */

public Builder() { throw new RuntimeException("Stub!"); }

/**
 * Adds a unicode locale attribute, if not already present, otherwise
 * has no effect. The attribute must not be null and must be
 * {@linkplain java.util.Locale# well-formed} or an exception
 * is thrown.
 *
 * @param attribute the attribute
 * @return This builder.
 * @throws java.lang.NullPointerException if {@code attribute} is null
 * @throws java.util.IllformedLocaleException if {@code attribute} is ill-formed
 * @see #setExtension(char, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder addUnicodeLocaleAttribute(@androidx.annotation.RecentlyNonNull java.lang.String attribute) { throw new RuntimeException("Stub!"); }

/**
 * Returns an instance of {@code Locale} obtained from the fields set
 * on this builder.
 *
 * <p>This applies the conversions listed in {@link java.util.Locale#forLanguageTag Locale.forLanguageTag}
 * when constructing a Locale. (Legacy tags are handled in
 * {@link #setLanguageTag}.)
 *
 * @return A Locale.
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale build() { throw new RuntimeException("Stub!"); }

/**
 * Resets the builder to its initial, empty state.
 *
 * @return This builder.
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder clear() { throw new RuntimeException("Stub!"); }

/**
 * Resets the extensions to their initial, empty state.
 * Language, script, region and variant are unchanged.
 *
 * @return This builder.
 * @see #setExtension(char, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder clearExtensions() { throw new RuntimeException("Stub!"); }

/**
 * Removes a unicode locale attribute, if present, otherwise has no
 * effect.  The attribute must not be null and must be
 * {@linkplain java.util.Locale# well-formed} or an exception
 * is thrown.
 *
 * <p>Attribute comparison for removal is case-insensitive.
 *
 * @param attribute the attribute
 * @return This builder.
 * @throws java.lang.NullPointerException if {@code attribute} is null
 * @throws java.util.IllformedLocaleException if {@code attribute} is ill-formed
 * @see #setExtension(char, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder removeUnicodeLocaleAttribute(@androidx.annotation.RecentlyNonNull java.lang.String attribute) { throw new RuntimeException("Stub!"); }

/**
 * Sets the extension for the given key. If the value is null or the
 * empty string, the extension is removed.  Otherwise, the extension
 * must be {@linkplain java.util.Locale# well-formed} or an exception
 * is thrown.
 *
 * <p><b>Note:</b> The key {@link java.util.Locale#UNICODE_LOCALE_EXTENSION  UNICODE_LOCALE_EXTENSION} ('u') is used for the Unicode locale extension.
 * Setting a value for this key replaces any existing Unicode locale key/type
 * pairs with those defined in the extension.
 *
 * <p><b>Note:</b> The key {@link java.util.Locale#PRIVATE_USE_EXTENSION  PRIVATE_USE_EXTENSION} ('x') is used for the private use code. To be
 * well-formed, the value for this key needs only to have subtags of one to
 * eight alphanumeric characters, not two to eight as in the general case.
 *
 * @param key the extension key
 * @param value the extension value
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code key} is illegal
 * or {@code value} is ill-formed
 * @see #setUnicodeLocaleKeyword(String, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setExtension(char key, @androidx.annotation.RecentlyNullable java.lang.String value) { throw new RuntimeException("Stub!"); }

/**
 * Sets the language.  If {@code language} is the empty string or
 * null, the language in this {@code Builder} is removed.  Otherwise,
 * the language must be {@linkplain java.util.Locale# well-formed}
 * or an exception is thrown.
 *
 * <p>The typical language value is a two or three-letter language
 * code as defined in ISO639.
 *
 * @param language the language
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code language} is ill-formed
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setLanguage(@androidx.annotation.RecentlyNullable java.lang.String language) { throw new RuntimeException("Stub!"); }

/**
 * Resets the Builder to match the provided IETF BCP 47
 * language tag.  Discards the existing state.  Null and the
 * empty string cause the builder to be reset, like {@link
 * #clear}.  Legacy tags (see {@link java.util.Locale#forLanguageTag  }) are converted to their canonical
 * form before being processed.  Otherwise, the language tag
 * must be well-formed (see {@link java.util.Locale Locale}) or an exception is
 * thrown (unlike {@code Locale.forLanguageTag}, which
 * just discards ill-formed and following portions of the
 * tag).
 *
 * @param languageTag the language tag
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code languageTag} is ill-formed
 * @see java.util.Locale#forLanguageTag(String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setLanguageTag(@androidx.annotation.RecentlyNonNull java.lang.String languageTag) { throw new RuntimeException("Stub!"); }

/**
 * Resets the {@code Builder} to match the provided
 * {@code locale}.  Existing state is discarded.
 *
 * <p>All fields of the locale must be well-formed, see {@link java.util.Locale Locale}.
 *
 * <p>Locales with any ill-formed fields cause
 * {@code IllformedLocaleException} to be thrown, except for the
 * following three cases which are accepted for compatibility
 * reasons:<ul>
 * <li>Locale("ja", "JP", "JP") is treated as "ja-JP-u-ca-japanese"
 * <li>Locale("th", "TH", "TH") is treated as "th-TH-u-nu-thai"
 * <li>Locale("no", "NO", "NY") is treated as "nn-NO"</ul>
 *
 * @param locale the locale
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code locale} has
 * any ill-formed fields.
 * @throws java.lang.NullPointerException if {@code locale} is null.
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setLocale(@androidx.annotation.RecentlyNonNull java.util.Locale locale) { throw new RuntimeException("Stub!"); }

/**
 * Sets the region.  If region is null or the empty string, the region
 * in this {@code Builder} is removed.  Otherwise,
 * the region must be {@linkplain java.util.Locale# well-formed} or an
 * exception is thrown.
 *
 * <p>The typical region value is a two-letter ISO 3166 code or a
 * three-digit UN M.49 area code.
 *
 * <p>The country value in the {@code Locale} obtained from a
 * {@code Builder} is always normalized to upper case.
 *
 * @param region the region
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code region} is ill-formed
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setRegion(@androidx.annotation.RecentlyNullable java.lang.String region) { throw new RuntimeException("Stub!"); }

/**
 * Sets the script. If {@code script} is null or the empty string,
 * the script in this {@code Builder} is removed.
 * Otherwise, the script must be {@linkplain java.util.Locale# well-formed} or an
 * exception is thrown.
 *
 * <p>The typical script value is a four-letter script code as defined by ISO 15924.
 *
 * @param script the script
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code script} is ill-formed
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setScript(@androidx.annotation.RecentlyNullable java.lang.String script) { throw new RuntimeException("Stub!"); }

/**
 * Sets the Unicode locale keyword type for the given key.  If the type
 * is null, the Unicode keyword is removed.  Otherwise, the key must be
 * non-null and both key and type must be {@linkplain java.util.Locale# well-formed} or an exception is thrown.
 *
 * <p>Keys and types are converted to lower case.
 *
 * <p><b>Note</b>:Setting the 'u' extension via {@link #setExtension}
 * replaces all Unicode locale keywords with those defined in the
 * extension.
 *
 * @param key the Unicode locale key
 * @param type the Unicode locale type
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code key} or {@code type}
 * is ill-formed
 * @throws java.lang.NullPointerException if {@code key} is null
 * @see #setExtension(char, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setUnicodeLocaleKeyword(@androidx.annotation.RecentlyNonNull java.lang.String key, @androidx.annotation.RecentlyNullable java.lang.String type) { throw new RuntimeException("Stub!"); }

/**
 * Sets the variant.  If variant is null or the empty string, the
 * variant in this {@code Builder} is removed.  Otherwise, it
 * must consist of one or more {@linkplain java.util.Locale# well-formed}
 * subtags, or an exception is thrown.
 *
 * <p><b>Note:</b> This method checks if {@code variant}
 * satisfies the IETF BCP 47 variant subtag's syntax requirements,
 * and normalizes the value to lowercase letters.  However,
 * the {@code Locale} class does not impose any syntactic
 * restriction on variant, and the variant value in
 * {@code Locale} is case sensitive.  To set such a variant,
 * use {@link java.util.Locale#of(java.lang.String,java.lang.String,java.lang.String) Locale.of(String, String, String)}.
 *
 * @param variant the variant
 * @return This builder.
 * @throws java.util.IllformedLocaleException if {@code variant} is ill-formed
 * @see java.util.Locale#of(String, String, String)
 */

@androidx.annotation.RecentlyNonNull
public java.util.Locale.Builder setVariant(@androidx.annotation.RecentlyNullable java.lang.String variant) { throw new RuntimeException("Stub!"); }
}

/**
 * Enum for locale categories.  These locale categories are used to get/set
 * the default locale for the specific functionality represented by the
 * category.
 *
 * @see #getDefault(Locale.Category)
 * @see #setDefault(Locale.Category, Locale)
 * @since 1.7
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public enum Category {
/**
 * Category used to represent the default locale for
 * displaying user interfaces.
 */

DISPLAY,
/**
 * Category used to represent the default locale for
 * formatting dates, numbers, and/or currencies.
 */

FORMAT;
}

/**
 * This enum provides constants to select a filtering mode for locale
 * matching. Refer to <a href="https://tools.ietf.org/html/rfc4647">RFC 4647
 * Matching of Language Tags</a> for details.
 *
 * <p>As an example, think of two Language Priority Lists each of which
 * includes only one language range and a set of following language tags:
 *
 * <pre>
 *    de (German)
 *    de-DE (German, Germany)
 *    de-Deva (German, in Devanagari script)
 *    de-Deva-DE (German, in Devanagari script, Germany)
 *    de-DE-1996 (German, Germany, orthography of 1996)
 *    de-Latn-DE (German, in Latin script, Germany)
 *    de-Latn-DE-1996 (German, in Latin script, Germany, orthography of 1996)
 * </pre>
 *
 * The filtering method will behave as follows:
 *
 * <table class="striped">
 * <caption>Filtering method behavior</caption>
 * <thead>
 * <tr>
 * <th scope="col">Filtering Mode</th>
 * <th scope="col">Language Priority List: {@code "de-DE"}</th>
 * <th scope="col">Language Priority List: {@code "de-*-DE"}</th>
 * </tr>
 * </thead>
 * <tbody>
 * <tr>
 * <th scope="row" style="vertical-align:top">
 * {@link java.util.Locale.FilteringMode#AUTOSELECT_FILTERING AUTOSELECT_FILTERING}
 * </th>
 * <td style="vertical-align:top">
 * Performs <em>basic</em> filtering and returns {@code "de-DE"} and
 * {@code "de-DE-1996"}.
 * </td>
 * <td style="vertical-align:top">
 * Performs <em>extended</em> filtering and returns {@code "de-DE"},
 * {@code "de-Deva-DE"}, {@code "de-DE-1996"}, {@code "de-Latn-DE"}, and
 * {@code "de-Latn-DE-1996"}.
 * </td>
 * </tr>
 * <tr>
 * <th scope="row" style="vertical-align:top">
 * {@link java.util.Locale.FilteringMode#EXTENDED_FILTERING EXTENDED_FILTERING}
 * </th>
 * <td style="vertical-align:top">
 * Performs <em>extended</em> filtering and returns {@code "de-DE"},
 * {@code "de-Deva-DE"}, {@code "de-DE-1996"}, {@code "de-Latn-DE"}, and
 * {@code "de-Latn-DE-1996"}.
 * </td>
 * <td style="vertical-align:top">Same as above.</td>
 * </tr>
 * <tr>
 * <th scope="row" style="vertical-align:top">
 * {@link java.util.Locale.FilteringMode#IGNORE_EXTENDED_RANGES IGNORE_EXTENDED_RANGES}
 * </th>
 * <td style="vertical-align:top">
 * Performs <em>basic</em> filtering and returns {@code "de-DE"} and
 * {@code "de-DE-1996"}.
 * </td>
 * <td style="vertical-align:top">
 * Performs <em>basic</em> filtering and returns {@code null} because
 * nothing matches.
 * </td>
 * </tr>
 * <tr>
 * <th scope="row" style="vertical-align:top">
 * {@link java.util.Locale.FilteringMode#MAP_EXTENDED_RANGES MAP_EXTENDED_RANGES}
 * </th>
 * <td style="vertical-align:top">Same as above.</td>
 * <td style="vertical-align:top">
 * Performs <em>basic</em> filtering and returns {@code "de-DE"} and
 * {@code "de-DE-1996"} because {@code "de-*-DE"} is mapped to
 * {@code "de-DE"}.
 * </td>
 * </tr>
 * <tr>
 * <th scope="row" style="vertical-align:top">
 * {@link java.util.Locale.FilteringMode#REJECT_EXTENDED_RANGES REJECT_EXTENDED_RANGES}
 * </th>
 * <td style="vertical-align:top">Same as above.</td>
 * <td style="vertical-align:top">
 * Throws {@link java.lang.IllegalArgumentException IllegalArgumentException} because {@code "de-*-DE"} is
 * not a valid basic language range.
 * </td>
 * </tr>
 * </tbody>
 * </table>
 *
 * @spec https://www.rfc-editor.org/info/rfc4647 RFC 4647: Matching of Language Tags
 * @see #filter(List, Collection, FilteringMode)
 * @see #filterTags(List, Collection, FilteringMode)
 *
 * @since 1.8
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public enum FilteringMode {
/**
 * Specifies automatic filtering mode based on the given Language
 * Priority List consisting of language ranges. If all of the ranges
 * are basic, basic filtering is selected. Otherwise, extended
 * filtering is selected.
 */

AUTOSELECT_FILTERING,
/**
 * Specifies extended filtering.
 */

EXTENDED_FILTERING,
/**
 * Specifies basic filtering: Note that any extended language ranges
 * included in the given Language Priority List are ignored.
 */

IGNORE_EXTENDED_RANGES,
/**
 * Specifies basic filtering: If any extended language ranges are
 * included in the given Language Priority List, they are mapped to the
 * basic language range. Specifically, a language range starting with a
 * subtag {@code "*"} is treated as a language range {@code "*"}. For
 * example, {@code "*-US"} is treated as {@code "*"}. If {@code "*"} is
 * not the first subtag, {@code "*"} and extra {@code "-"} are removed.
 * For example, {@code "ja-*-JP"} is mapped to {@code "ja-JP"}.
 */

MAP_EXTENDED_RANGES,
/**
 * Specifies basic filtering: If any extended language ranges are
 * included in the given Language Priority List, the list is rejected
 * and the filtering method throws {@link java.lang.IllegalArgumentException IllegalArgumentException}.
 */

REJECT_EXTENDED_RANGES;
}

/**
 * Enum for specifying the type defined in ISO 3166. This enum is used to
 * retrieve the two-letter ISO3166-1 alpha-2, three-letter ISO3166-1
 * alpha-3, four-letter ISO3166-3 country codes.
 *
 * @see #getISOCountries(Locale.IsoCountryCode)
 * @since 9
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public enum IsoCountryCode {
/**
 * PART1_ALPHA2 is used to represent the ISO3166-1 alpha-2 two letter
 * country codes.
 */

PART1_ALPHA2,
/**
 *
 * PART1_ALPHA3 is used to represent the ISO3166-1 alpha-3 three letter
 * country codes.
 */

PART1_ALPHA3,
/**
 * PART3 is used to represent the ISO3166-3 four letter country codes.
 */

PART3;
}

/**
 * This class expresses a <em>Language Range</em> defined in
 * <a href="https://tools.ietf.org/html/rfc4647">RFC 4647 Matching of
 * Language Tags</a>. A language range is an identifier which is used to
 * select language tag(s) meeting specific requirements by using the
 * mechanisms described in {@linkplain java.util.Locale#  Matching}. A list which represents a user's preferences and consists
 * of language ranges is called a <em>Language Priority List</em>.
 *
 * <p>There are two types of language ranges: basic and extended. In RFC
 * 4647, the syntax of language ranges is expressed in
 * <a href="https://tools.ietf.org/html/rfc4234">ABNF</a> as follows:
 * <blockquote>
 * <pre>
 *     basic-language-range    = (1*8ALPHA *("-" 1*8alphanum)) / "*"
 *     extended-language-range = (1*8ALPHA / "*")
 *                               *("-" (1*8alphanum / "*"))
 *     alphanum                = ALPHA / DIGIT
 * </pre>
 * </blockquote>
 * For example, {@code "en"} (English), {@code "ja-JP"} (Japanese, Japan),
 * {@code "*"} (special language range which matches any language tag) are
 * basic language ranges, whereas {@code "*-CH"} (any languages,
 * Switzerland), {@code "es-*"} (Spanish, any regions), and
 * {@code "zh-Hant-*"} (Traditional Chinese, any regions) are extended
 * language ranges.
 *
 * @spec https://www.rfc-editor.org/info/rfc4234 RFC 4234: Augmented BNF for Syntax Specifications: ABNF
 * @spec https://www.rfc-editor.org/info/rfc4647 RFC 4647: Matching of Language Tags
 * @see #filter
 * @see #filterTags
 * @see #lookup
 * @see #lookupTag
 *
 * @since 1.8
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public static final class LanguageRange {

/**
 * Constructs a {@code LanguageRange} using the given {@code range}.
 * Note that no validation is done against the IANA Language Subtag
 * Registry at time of construction.
 *
 * <p>This is equivalent to {@code LanguageRange(range, MAX_WEIGHT)}.
 *
 * @param range a language range
 * @throws java.lang.NullPointerException if the given {@code range} is
 *     {@code null}
 * @throws java.lang.IllegalArgumentException if the given {@code range} does not
 * comply with the syntax of the language range mentioned in RFC 4647
 */

public LanguageRange(@androidx.annotation.RecentlyNonNull java.lang.String range) { throw new RuntimeException("Stub!"); }

/**
 * Constructs a {@code LanguageRange} using the given {@code range} and
 * {@code weight}. Note that no validation is done against the IANA
 * Language Subtag Registry at time of construction.
 *
 * @param range  a language range
 * @param weight a weight value between {@code MIN_WEIGHT} and
 *     {@code MAX_WEIGHT}
 * @throws java.lang.NullPointerException if the given {@code range} is
 *     {@code null}
 * @throws java.lang.IllegalArgumentException if the given {@code range} does not
 * comply with the syntax of the language range mentioned in RFC 4647
 * or if the given {@code weight} is less than {@code MIN_WEIGHT}
 * or greater than {@code MAX_WEIGHT}
 */

public LanguageRange(@androidx.annotation.RecentlyNonNull java.lang.String range, double weight) { throw new RuntimeException("Stub!"); }

/**
 * Compares this object to the specified object. The result is true if
 * and only if the argument is not {@code null} and is a
 * {@code LanguageRange} object that contains the same {@code range}
 * and {@code weight} values as this object.
 *
 * @param obj the object to compare with
 * @return  {@code true} if this object's {@code range} and
 *     {@code weight} are the same as the {@code obj}'s; {@code false}
 *     otherwise.
 */

public boolean equals(@androidx.annotation.RecentlyNullable java.lang.Object obj) { throw new RuntimeException("Stub!"); }

/**
 * Returns the language range of this {@code LanguageRange}.
 *
 * @return the language range.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String getRange() { throw new RuntimeException("Stub!"); }

/**
 * Returns the weight of this {@code LanguageRange}.
 *
 * @return the weight value.
 */

public double getWeight() { throw new RuntimeException("Stub!"); }

/**
 * {@return a hash code value for this object}
 */

public int hashCode() { throw new RuntimeException("Stub!"); }

/**
 * Generates a new customized Language Priority List using the given
 * {@code priorityList} and {@code map}. If the given {@code map} is
 * empty, this method returns a copy of the given {@code priorityList}.
 *
 * <p>In the map, a key represents a language range whereas a value is
 * a list of equivalents of it. {@code '*'} cannot be used in the map.
 * Each equivalent language range has the same weight value as its
 * original language range.
 *
 * <pre>
 *  An example of map:
 *    <b>Key</b>                            <b>Value</b>
 *      "zh" (Chinese)                 "zh",
 *                                     "zh-Hans"(Simplified Chinese)
 *      "zh-HK" (Chinese, Hong Kong)   "zh-HK"
 *      "zh-TW" (Chinese, Taiwan)      "zh-TW"
 * </pre>
 *
 * The customization is performed after modification using the IANA
 * Language Subtag Registry.
 *
 * <p>For example, if a user's Language Priority List consists of five
 * language ranges ({@code "zh"}, {@code "zh-CN"}, {@code "en"},
 * {@code "zh-TW"}, and {@code "zh-HK"}), the newly generated Language
 * Priority List which is customized using the above map example will
 * consists of {@code "zh"}, {@code "zh-Hans"}, {@code "zh-CN"},
 * {@code "zh-Hans-CN"}, {@code "en"}, {@code "zh-TW"}, and
 * {@code "zh-HK"}.
 *
 * <p>{@code "zh-HK"} and {@code "zh-TW"} aren't converted to
 * {@code "zh-Hans-HK"} nor {@code "zh-Hans-TW"} even if they are
 * included in the Language Priority List. In this example, mapping
 * is used to clearly distinguish Simplified Chinese and Traditional
 * Chinese.
 *
 * <p>If the {@code "zh"}-to-{@code "zh"} mapping isn't included in the
 * map, a simple replacement will be performed and the customized list
 * won't include {@code "zh"} and {@code "zh-CN"}.
 *
 * @param priorityList user's Language Priority List
 * @param map a map containing information to customize language ranges
 * @return a new Language Priority List with customization. The list is
 *     modifiable.
 * @throws java.lang.NullPointerException if {@code priorityList} is {@code null}
 * @see #parse(String, Map)
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.util.Locale.LanguageRange> mapEquivalents(@androidx.annotation.RecentlyNonNull java.util.List<java.util.Locale.LanguageRange> priorityList, @androidx.annotation.RecentlyNonNull java.util.Map<java.lang.String,java.util.List<java.lang.String>> map) { throw new RuntimeException("Stub!"); }

/**
 * Parses the given {@code ranges} to generate a Language Priority List.
 *
 * <p>This method performs a syntactic check for each language range in
 * the given {@code ranges} but doesn't do validation using the IANA
 * Language Subtag Registry.
 *
 * <p>The {@code ranges} to be given can take one of the following
 * forms:
 *
 * <pre>
 *   "Accept-Language: ja,en;q=0.4"  (weighted list with Accept-Language prefix)
 *   "ja,en;q=0.4"                   (weighted list)
 *   "ja,en"                         (prioritized list)
 * </pre>
 *
 * In a weighted list, each language range is given a weight value.
 * The weight value is identical to the "quality value" in
 * <a href="https://tools.ietf.org/html/rfc2616">RFC 2616</a>, and it
 * expresses how much the user prefers  the language. A weight value is
 * specified after a corresponding language range followed by
 * {@code ";q="}, and the default weight value is {@code MAX_WEIGHT}
 * when it is omitted.
 *
 * <p>Unlike a weighted list, language ranges in a prioritized list
 * are sorted in the descending order based on its priority. The first
 * language range has the highest priority and meets the user's
 * preference most.
 *
 * <p>In either case, language ranges are sorted in descending order in
 * the Language Priority List based on priority or weight. If a
 * language range appears in the given {@code ranges} more than once,
 * only the first one is included on the Language Priority List.
 *
 * <p>The returned list consists of language ranges from the given
 * {@code ranges} and their equivalents found in the IANA Language
 * Subtag Registry. For example, if the given {@code ranges} is
 * {@code "Accept-Language: iw,en-us;q=0.7,en;q=0.3"}, the elements in
 * the list to be returned are:
 *
 * <pre>
 *  <b>Range</b>                                   <b>Weight</b>
 *    "iw" (older tag for Hebrew)             1.0
 *    "he" (new preferred code for Hebrew)    1.0
 *    "en-us" (English, United States)        0.7
 *    "en" (English)                          0.3
 * </pre>
 *
 * Two language ranges, {@code "iw"} and {@code "he"}, have the same
 * highest priority in the list. By adding {@code "he"} to the user's
 * Language Priority List, locale-matching method can find Hebrew as a
 * matching locale (or language tag) even if the application or system
 * offers only {@code "he"} as a supported locale (or language tag).
 *
 * @param ranges a list of comma-separated language ranges or a list of
 *     language ranges in the form of the "Accept-Language" header
 *     defined in <a href="https://tools.ietf.org/html/rfc2616">RFC
 *     2616</a>
 * @return a Language Priority List consisting of language ranges
 *     included in the given {@code ranges} and their equivalent
 *     language ranges if available. The list is modifiable.
 * @throws java.lang.NullPointerException if {@code ranges} is null
 * @throws java.lang.IllegalArgumentException if a language range or a weight
 *     found in the given {@code ranges} is ill-formed
 * @spec https://www.rfc-editor.org/info/rfc2616 RFC 2616: Hypertext Transfer Protocol -- HTTP/1.1
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.util.Locale.LanguageRange> parse(@androidx.annotation.RecentlyNonNull java.lang.String ranges) { throw new RuntimeException("Stub!"); }

/**
 * Parses the given {@code ranges} to generate a Language Priority
 * List, and then customizes the list using the given {@code map}.
 * This method is equivalent to
 * {@code mapEquivalents(parse(ranges), map)}.
 *
 * @param ranges a list of comma-separated language ranges or a list
 *     of language ranges in the form of the "Accept-Language" header
 *     defined in <a href="https://tools.ietf.org/html/rfc2616">RFC
 *     2616</a>
 * @param map a map containing information to customize language ranges
 * @return a Language Priority List with customization. The list is
 *     modifiable.
 * @throws java.lang.NullPointerException if {@code ranges} is null
 * @throws java.lang.IllegalArgumentException if a language range or a weight
 *     found in the given {@code ranges} is ill-formed
 * @spec https://www.rfc-editor.org/info/rfc2616 RFC 2616: Hypertext Transfer Protocol -- HTTP/1.1
 * @see #parse(String)
 * @see #mapEquivalents
 */

@androidx.annotation.RecentlyNonNull
public static java.util.List<java.util.Locale.LanguageRange> parse(@androidx.annotation.RecentlyNonNull java.lang.String ranges, @androidx.annotation.RecentlyNonNull java.util.Map<java.lang.String,java.util.List<java.lang.String>> map) { throw new RuntimeException("Stub!"); }

/**
 * Returns an informative string representation of this {@code LanguageRange}
 * object, consisting of language range and weight if the range is
 * weighted and the weight is less than the max weight.
 *
 * @return a string representation of this {@code LanguageRange} object.
 */

@androidx.annotation.RecentlyNonNull
public java.lang.String toString() { throw new RuntimeException("Stub!"); }

/**
 * A constant holding the maximum value of weight, 1.0, which indicates
 * that the language range is a good fit for the user.
 */

public static final double MAX_WEIGHT = 1.0;

/**
 * A constant holding the minimum value of weight, 0.0, which indicates
 * that the language range is not a good fit for the user.
 */

public static final double MIN_WEIGHT = 0.0;
}

}

