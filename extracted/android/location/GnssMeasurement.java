/*
 * Copyright (C) 2014 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License
 */


package android.location;


/**
 * A class representing a GNSS satellite measurement, containing raw and computed information.
 */

@SuppressWarnings({"unchecked", "deprecation", "all"})
public final class GnssMeasurement implements android.os.Parcelable {

GnssMeasurement() { throw new RuntimeException("Stub!"); }

public int describeContents() { throw new RuntimeException("Stub!"); }

/**
 * Gets the accumulated delta range since the last channel reset, in meters.
 *
 * <p>The error estimate for this value is {@link #getAccumulatedDeltaRangeUncertaintyMeters()}.
 *
 * <p>The availability of the value is represented by {@link #getAccumulatedDeltaRangeState()}.
 *
 * <p>A positive value indicates that the SV is moving away from the receiver.
 * The sign of {@link #getAccumulatedDeltaRangeMeters()} and its relation to the sign of
 * {@link #getCarrierPhase()} is given by the equation:
 *
 * <pre>
 *          accumulated delta range = -k * carrier phase    (where k is a constant)</pre>
 *
 * <p>Similar to the concept of an RTCM "Phaserange", when the accumulated delta range is
 * initially chosen, and whenever it is reset, it will retain the integer nature
 * of the relative carrier phase offset between satellites observed by this receiver, such that
 * the double difference of this value between receivers and satellites may be used, together
 * with integer ambiguity resolution, to determine highly precise relative location between
 * receivers.
 *
 * <p>The alignment of the phase measurement will not be adjusted by the receiver so the
 * in-phase and quadrature phase components will have a quarter cycle offset as they do when
 * transmitted from the satellites. If the measurement is from a combination of the in-phase
 * and quadrature phase components, then the alignment of the phase measurement will be aligned
 * to the in-phase component.
 */

public double getAccumulatedDeltaRangeMeters() { throw new RuntimeException("Stub!"); }

/**
 * Gets 'Accumulated Delta Range' state.
 *
 * <p>This indicates the state of the {@link #getAccumulatedDeltaRangeMeters()} measurement. See
 * the table below for a detailed interpretation of each state.
 *
 * <table border="1">
 * <thead>
 * <tr>
 * <th>ADR_STATE</th>
 * <th>Time of relevance</th>
 * <th>Interpretation</th>
 * </tr>
 * </thead>
 * <tbody>
 * <tr>
 * <td>UNKNOWN</td>
 * <td>ADR(t)</td>
 * <td>No valid carrier phase information is available at time t.</td>
 * </tr>
 * <tr>
 * <td>VALID</td>
 * <td>ADR(t)</td>
 * <td>Valid carrier phase information is available at time t. This indicates that this
 * measurement can be used as a reference for future measurements. However, to compare it to
 * previous measurements to compute delta range, other bits should be checked. Specifically,
 * it can be used for delta range computation if it is valid and has no reset or cycle  slip at
 * this epoch i.e. if VALID_BIT == 1 && CYCLE_SLIP_BIT == 0 && RESET_BIT == 0.</td>
 * </tr>
 * <tr>
 * <td>RESET</td>
 * <td>ADR(t) - ADR(t-1)</td>
 * <td>Carrier phase accumulation has been restarted between current time t and previous time
 * t-1. This indicates that this measurement can be used as a reference for future measurements,
 * but it should not be compared to previous measurements to compute delta range.</td>
 * </tr>
 * <tr>
 * <td>CYCLE_SLIP</td>
 * <td>ADR(t) - ADR(t-1)</td>
 * <td>Cycle slip(s) have been detected between the current time t and previous time t-1. This
 * indicates that this measurement can be used as a reference for future measurements. Clients
 * can use a measurement with a cycle slip to compute delta range against previous measurements
 * at their own risk.</td>
 * </tr>
 * <tr>
 * <td>HALF_CYCLE_RESOLVED</td>
 * <td>ADR(t)</td>
 * <td>Half cycle ambiguity is resolved at time t.</td>
 * </tr>
 * <tr>
 * <td>HALF_CYCLE_REPORTED</td>
 * <td>ADR(t)</td>
 * <td>Half cycle ambiguity is reported at time t.</td>
 * </tr>
 * </tbody>
 * </table>

 * @return Value is either <code>0</code> or a combination of {@link android.location.GnssMeasurement#ADR_STATE_UNKNOWN}, {@link android.location.GnssMeasurement#ADR_STATE_VALID}, {@link android.location.GnssMeasurement#ADR_STATE_RESET}, {@link android.location.GnssMeasurement#ADR_STATE_CYCLE_SLIP}, {@link android.location.GnssMeasurement#ADR_STATE_HALF_CYCLE_RESOLVED}, and {@link android.location.GnssMeasurement#ADR_STATE_HALF_CYCLE_REPORTED}
 */

public int getAccumulatedDeltaRangeState() { throw new RuntimeException("Stub!"); }

/**
 * Gets the accumulated delta range's uncertainty (1-Sigma) in meters.
 *
 * <p>The uncertainty is represented as an absolute (single sided) value.
 *
 * <p>The status of the value is represented by {@link #getAccumulatedDeltaRangeState()}.
 */

public double getAccumulatedDeltaRangeUncertaintyMeters() { throw new RuntimeException("Stub!"); }

/**
 * Gets the Automatic Gain Control level in dB.
 *
 * <p> AGC acts as a variable gain amplifier adjusting the power of the incoming signal. The AGC
 * level may be used to indicate potential interference. Higher gain (and/or lower input power)
 * shall be output as a positive number. Hence in cases of strong jamming, in the band of this
 * signal, this value will go more negative. This value must be consistent given the same level
 * of the incoming signal power.
 *
 * <p> Note: Different hardware designs (e.g. antenna, pre-amplification, or other RF HW
 * components) may also affect the typical output of of this value on any given hardware design
 * in an open sky test - the important aspect of this output is that changes in this value are
 * indicative of changes on input signal power in the frequency band for this measurement.
 *
 * <p> This field is part of the GnssMeasurement object so it is only reported when the GNSS
 * measurement is reported. E.g., when a GNSS signal is too weak to be acquired, the AGC value
 * is not reported.
 *
 * <p> The value is only available if {@link #hasAutomaticGainControlLevelDb()} is {@code true}
 *
 * @deprecated Use {@link android.location.GnssMeasurementsEvent#getGnssAutomaticGainControls() GnssMeasurementsEvent.getGnssAutomaticGainControls()} instead.
 */

@Deprecated
public double getAutomaticGainControlLevelDb() { throw new RuntimeException("Stub!"); }

/**
 * Gets the baseband carrier-to-noise density in dB-Hz.
 *
 * <p>Typical range: 10-50 dB-Hz. The range of possible baseband C/N0 values is 0-63 dB-Hz to
 * handle some edge cases.
 *
 * <p>The value contains the measured C/N0 for the signal at the baseband. This is typically
 * a few dB weaker than the value estimated for C/N0 at the antenna port, which is reported
 * in {@link #getCn0DbHz()}.

 * @return Value is between 0 and 63 inclusive
 */

public double getBasebandCn0DbHz() { throw new RuntimeException("Stub!"); }

/**
 * The number of full carrier cycles between the satellite and the receiver.
 *
 * <p>The reference frequency is given by the value of {@link #getCarrierFrequencyHz()}.
 *
 * <p>The value is only available if {@link #hasCarrierCycles()} is {@code true}.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeMeters()} instead.
 */

@Deprecated
public long getCarrierCycles() { throw new RuntimeException("Stub!"); }

/**
 * Gets the carrier frequency of the tracked signal.
 *
 * <p>For example it can be the GPS central frequency for L1 = 1575.45 MHz, or L2 = 1227.60 MHz,
 * L5 = 1176.45 MHz, varying GLO channels, etc.
 *
 * <p>The value is only available if {@link #hasCarrierFrequencyHz()} is {@code true}.
 *
 * @return the carrier frequency of the signal tracked in Hz.
 */

public float getCarrierFrequencyHz() { throw new RuntimeException("Stub!"); }

/**
 * Gets the RF phase detected by the receiver.
 *
 * <p>Range: [0.0, 1.0].
 *
 * <p>This is the fractional part of the complete carrier phase measurement.
 *
 * <p>The reference frequency is given by the value of {@link #getCarrierFrequencyHz()}.
 *
 * <p>The error estimate for this value is {@link #getCarrierPhaseUncertainty()}.
 *
 * <p>The value is only available if {@link #hasCarrierPhase()} is {@code true}.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeMeters()} instead.
 */

@Deprecated
public double getCarrierPhase() { throw new RuntimeException("Stub!"); }

/**
 * Gets the carrier-phase's uncertainty (1-Sigma).
 *
 * <p>The uncertainty is represented as an absolute (single sided) value.
 *
 * <p>The value is only available if {@link #hasCarrierPhaseUncertainty()} is {@code true}.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeUncertaintyMeters()} instead.
 */

@Deprecated
public double getCarrierPhaseUncertainty() { throw new RuntimeException("Stub!"); }

/**
 * Gets the Carrier-to-noise density in dB-Hz.
 *
 * <p>Typical range: 10-50 dB-Hz. The range of possible C/N0 values is 0-63 dB-Hz to handle
 * some edge cases.
 *
 * <p>The value contains the measured C/N0 for the signal at the antenna input.

 * @return Value is between 0 and 63 inclusive
 */

public double getCn0DbHz() { throw new RuntimeException("Stub!"); }

/**
 * Gets the GNSS measurement's code type.
 *
 * <p>Similar to the Attribute field described in RINEX 4.00, e.g., in Tables 9-16 (see
 * https://igs.org/wg/rinex/#documents-formats).
 *
 * <p>Returns "A" for GALILEO E1A, GALILEO E6A, NavIC L5A SPS, NavIC SA SPS, GLONASS G1a L1OCd,
 * GLONASS G2a L2CSI.
 *
 * <p>Returns "B" for GALILEO E1B, GALILEO E6B, NavIC L5B RS (D), NavIC SB RS (D), GLONASS G1a
 * L1OCp, GLONASS G2a L2OCp, QZSS L1Sb.
 *
 * <p>Returns "C" for GPS L1 C/A, GPS L2 C/A, GLONASS G1 C/A, GLONASS G2 C/A, GALILEO E1C,
 * GALILEO E6C, SBAS L1 C/A, QZSS L1 C/A, NavIC L5C RS (P), NavIC SC RS (P).
 *
 * <p>Returns "D" for GPS L2 (L1(C/A) + (P2-P1) (semi-codeless)), QZSS L5S(I), BDS B1C Data,
 * BDS B2a Data, BDS B2b Data, BDS B2 (B2a+B2b) Data, BDS B3a Data, NavIC L1 Data.
 *
 * <p>Returns “E” for QZSS L1 C/B, QZSS L6E.
 *
 * <p>Returns "I" for GPS L5 I, GLONASS G3 I, GALILEO E5a I, GALILEO E5b I, GALILEO E5a+b I,
 * SBAS L5 I, QZSS L5 I, BDS B1 I, BDS B2 I, BDS B3 I.
 *
 * <p>Returns "L" for GPS L1C (P), GPS L2C (L), QZSS L1C (P), QZSS L2C (L), QZSS L6P, BDS
 * B1a Pilot.
 *
 * <p>Returns "M" for GPS L1M, GPS L2M.
 *
 * <p>Returns "N" for GPS L1 codeless, GPS L2 codeless.
 *
 * <p>Returns "P" for GPS L1P, GPS L2P, GLONASS G1P, GLONASS G2P, BDS B1C Pilot, BDS B2a Pilot,
 * BDS B2b Pilot, BDS B2 (B2a+B2b) Pilot, BDS B3a Pilot, QZSS L5S(Q), NavIC L1 Pilot.
 *
 * <p>Returns "Q" for GPS L5 Q, GLONASS G3 Q, GALILEO E5a Q, GALILEO E5b Q, GALILEO E5a+b Q,
 * SBAS L5 Q, QZSS L5 Q, BDS B1 Q, BDS B2 Q, BDS B3 Q.
 *
 * <p>Returns "S" for GPS L1C (D), GPS L2C (M), QZSS L1C (D), QZSS L2C (M), QZSS L6D, BDS B1a
 * Data.
 *
 * <p>Returns "W" for GPS L1 Z-tracking, GPS L2 Z-tracking.
 *
 * <p>Returns "X" for GPS L1C (D+P), GPS L2C (M+L), GPS L5 (I+Q), GLONASS G1a L1OCd+L1OCp,
 * GLONASS G2a L2CSI+L2OCp, GLONASS G3 (I+Q), GALILEO E1 (B+C), GALILEO E5a (I+Q), GALILEO
 * E5b (I+Q), GALILEO E5a+b (I+Q), GALILEO E6 (B+C), SBAS L5 (I+Q), QZSS L1C (D+P), QZSS L2C
 * (M+L), QZSS L5 (I+Q), QZSS L6 (D+P), BDS B1 (I+Q), BDS B1C Data+Pilot, BDS B2a Data+Pilot,
 * BDS B2 (I+Q), BDS B2 (B2a+B2b) Data+Pilot, BDS B3 (I+Q), NavIC L5 (B+C), NavIC S (B+C),
 * NavIC L1 Data+Pilot.
 *
 * <p>Returns "Y" for GPS L1Y, GPS L2Y.
 *
 * <p>Returns "Z" for GALILEO E1 (A+B+C), GALILEO E6 (A+B+C), QZSS L1S/L1-SAIF, QZSS L5S (I+Q),
 * QZSS L6(D+E), BDS B1A Data+Pilot, BDS B2b Data+Pilot, BDS B3a Data+Pilot.
 *
 * <p>Returns "UNKNOWN" if the GNSS Measurement's code type is unknown.
 *
 * <p>The code type is used to specify the observation descriptor defined in GNSS Observation
 * Data File Header Section Description in the RINEX standard (Version 4.00). In cases where
 * the code type does not align with the above listed values, the code type from the most
 * recent version of RINEX should be used. For example, if a code type "G" is added, this
 * string shall be set to "G".

 * @return This value cannot be {@code null}.
 */

@android.annotation.NonNull
public java.lang.String getCodeType() { throw new RuntimeException("Stub!"); }

/**
 * Gets the constellation type.
 *
 * <p>The return value is one of those constants with {@code CONSTELLATION_} prefix in
 * {@link android.location.GnssStatus GnssStatus}.

 * @return Value is {@link android.location.GnssStatus#CONSTELLATION_UNKNOWN}, {@link android.location.GnssStatus#CONSTELLATION_GPS}, {@link android.location.GnssStatus#CONSTELLATION_SBAS}, {@link android.location.GnssStatus#CONSTELLATION_GLONASS}, {@link android.location.GnssStatus#CONSTELLATION_QZSS}, {@link android.location.GnssStatus#CONSTELLATION_BEIDOU}, {@link android.location.GnssStatus#CONSTELLATION_GALILEO}, or {@link android.location.GnssStatus#CONSTELLATION_IRNSS}
 */

public int getConstellationType() { throw new RuntimeException("Stub!"); }

/**
 * Gets the GNSS measurement's inter-signal bias in nanoseconds with sub-nanosecond accuracy.
 *
 * <p>This value is the sum of the estimated receiver-side and the space-segment-side
 * inter-system bias, inter-frequency bias and inter-code bias, including:
 *
 * <ul>
 * <li>Receiver inter-constellation bias (with respect to the constellation in
 * {@link android.location.GnssClock#getReferenceConstellationTypeForIsb() .}
 */

public double getFullInterSignalBiasNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets the GNSS measurement's inter-signal bias uncertainty (1 sigma) in
 * nanoseconds with sub-nanosecond accuracy.
 *
 * <p>The value is only available if {@link #hasFullInterSignalBiasUncertaintyNanos()} is
 * {@code true}.

 * @return Value is 0.0 or greater
 */

public double getFullInterSignalBiasUncertaintyNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets a value indicating the 'multipath' state of the event.

 * @return Value is {@link android.location.GnssMeasurement#MULTIPATH_INDICATOR_UNKNOWN}, {@link android.location.GnssMeasurement#MULTIPATH_INDICATOR_DETECTED}, or {@link android.location.GnssMeasurement#MULTIPATH_INDICATOR_NOT_DETECTED}
 */

public int getMultipathIndicator() { throw new RuntimeException("Stub!"); }

/**
 * Gets the Pseudorange rate at the timestamp in m/s.
 *
 * <p>The error estimate for this value is
 * {@link #getPseudorangeRateUncertaintyMetersPerSecond()}.
 *
 * <p>The value is uncorrected, i.e. corrections for receiver and satellite clock frequency
 * errors are not included.
 *
 * <p>A positive 'uncorrected' value indicates that the SV is moving away from the receiver. The
 * sign of the 'uncorrected' 'pseudorange rate' and its relation to the sign of 'doppler shift'
 * is given by the equation:
 *
 * <pre>
 *      pseudorange rate = -k * doppler shift   (where k is a constant)</pre>
 */

public double getPseudorangeRateMetersPerSecond() { throw new RuntimeException("Stub!"); }

/**
 * Gets the pseudorange's rate uncertainty (1-Sigma) in m/s.
 *
 * <p>The uncertainty is represented as an absolute (single sided) value.
 */

public double getPseudorangeRateUncertaintyMetersPerSecond() { throw new RuntimeException("Stub!"); }

/**
 * Gets the received GNSS satellite time, at the measurement time, in nanoseconds.
 *
 * <p>The received satellite time is relative to the beginning of the system week for all
 * constellations except for Glonass where it is relative to the beginning of the Glonass
 * system day.
 *
 * <p>The table below indicates the valid range of the received GNSS satellite time. These
 * ranges depend on the constellation and code being tracked and the state of the tracking
 * algorithms given by the {@link #getState} method. The minimum value of this field is zero.
 * The maximum value of this field is determined by looking across all of the state flags
 * that are set, for the given constellation and code type, and finding the the maximum value
 * in this table.
 *
 * <p>For example, for GPS L1 C/A, if STATE_TOW_KNOWN is set, this field can be any value from 0
 * to 1 week (in nanoseconds), and for GAL E1B code, if only STATE_GAL_E1BC_CODE_LOCK is set,
 * then this field can be any value from 0 to 4 milliseconds (in nanoseconds.)
 *
 * <table border="1">
 *   <thead>
 *     <tr>
 *       <td />
 *       <td colspan="4"><strong>GPS/QZSS</strong></td>
 *       <td><strong>GLNS</strong></td>
 *       <td colspan="4"><strong>BDS</strong></td>
 *       <td colspan="3"><strong>GAL</strong></td>
 *       <td><strong>SBAS</strong></td>
 *       <td><strong>NavIC</strong></td>
 *     </tr>
 *     <tr>
 *       <td><strong>State Flag</strong></td>
 *       <td><strong>L1 C/A</strong></td>
 *       <td><strong>L1 C(P)</strong></td>
 *       <td><strong>L5I</strong></td>
 *       <td><strong>L5Q</strong></td>
 *       <td><strong>L1OF</strong></td>
 *       <td><strong>B1I (D1)</strong></td>
 *       <td><strong>B1I (D2)</strong></td>
 *       <td><strong>B1C (P)</strong></td>
 *       <td><strong>B2AQ </strong></td>
 *       <td><strong>E1B</strong></td>
 *       <td><strong>E1C</strong></td>
 *       <td><strong>E5AQ</strong></td>
 *       <td><strong>L1 C/A</strong></td>
 *       <td><strong>L5C</strong></td>
 *     </tr>
 *   </thead>
 *   <tbody>
 *     <tr>
 *       <td>
 *         <strong>STATE_UNKNOWN</strong>
 *       </td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *       <td>0</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_CODE_LOCK</strong>
 *       </td>
 *       <td>1 ms</td>
 *       <td>10 ms</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *       <td>10 ms</td>
 *       <td>1 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *       <td>1 ms</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_SYMBOL_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>10 ms</td>
 *       <td>-</td>
 *       <td>10 ms</td>
 *       <td>-</td>
 *       <td>2 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>2 ms</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_BIT_SYNC</strong>
 *       </td>
 *       <td>20 ms</td>
 *       <td>-</td>
 *       <td>20 ms</td>
 *       <td>-</td>
 *       <td>20 ms</td>
 *       <td>20 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>8 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>4 ms</td>
 *       <td>20 ms</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_SUBFRAME_SYNC</strong>
 *       </td>
 *       <td>6 s</td>
 *       <td>-</td>
 *       <td>6 s</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>6 s</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>100 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>100 ms</td>
 *       <td>-</td>
 *       <td>6 s</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_TOW_DECODED</strong>
 *       </td>
 *       <td>1 week</td>
 *       <td>-</td>
 *       <td>1 week</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>-</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_TOW_KNOWN</strong>
 *       </td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>-</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *       <td>1 week</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GLO_STRING_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>2 s</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GLO_TOD_DECODED</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 day</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GLO_TOD_KNOWN</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 day</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_BDS_D2_BIT_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>2 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_BDS_D2_SUBFRAME_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>600 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GAL_E1BC_CODE_LOCK</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>4 ms</td>
 *       <td>4 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GAL_E1C_2ND_CODE_LOCK</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>100 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_2ND_CODE_LOCK</strong>
 *       </td>
 *       <td>-</td>
 *       <td>18000 ms</td>
 *       <td>10 ms</td>
 *       <td>20 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>18000 ms</td>
 *       <td>100 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>100 ms</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_GAL_E1B_PAGE_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>2 s</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *     </tr>
 *     <tr>
 *       <td>
 *         <strong>STATE_SBAS_SYNC</strong>
 *       </td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>-</td>
 *       <td>1 s</td>
 *       <td>-</td>
 *     </tr>
 *   </tbody>
 * </table>
 *
 * <p>Note: TOW Known refers to the case where TOW is possibly not decoded over the air but has
 * been determined from other sources. If TOW decoded is set then TOW Known must also be set.
 *
 * <p>Note well: if there is any ambiguity in integer millisecond, STATE_MSEC_AMBIGUOUS must be
 * set accordingly, in the 'state' field. This value must be populated, unless the 'state' ==
 * STATE_UNKNOWN.
 *
 * <p>Note on optional flags:
 * <ul>
 *     <li> For L1 C/A and B1I, STATE_SYMBOL_SYNC is optional since the symbol length is the
 *     same as the bit length.
 *     <li> For L5Q and E5aQ, STATE_BIT_SYNC and STATE_SYMBOL_SYNC are optional since they are
 *     implied by STATE_CODE_LOCK.
 *     <li> STATE_2ND_CODE_LOCK for L5I is optional since it is implied by STATE_SYMBOL_SYNC.
 *     <li> STATE_2ND_CODE_LOCK for E1C is optional since it is implied by
 *     STATE_GAL_E1C_2ND_CODE_LOCK.
 *     <li> For E1B and E1C, STATE_SYMBOL_SYNC is optional, because it is implied by
 *     STATE_GAL_E1BC_CODE_LOCK.
 * </ul>
 */

public long getReceivedSvTimeNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets the error estimate (1-sigma) for the received GNSS time, in nanoseconds.
 */

public long getReceivedSvTimeUncertaintyNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets the GNSS measurement's satellite inter-signal bias in nanoseconds with sub-nanosecond
 * accuracy.
 *
 * <p>This value is the space-segment-side inter-system bias, inter-frequency bias and
 * inter-code bias, including:
 *
 * <ul>
 * <li>Master clock bias (e.g., GPS-GAL Time Offset (GGTO), GPS-UTC Time Offset (TauGps),
 * BDS-GLO Time Offset (BGTO))(with respect to the constellation in
 * {@link android.location.GnssClock#getReferenceConstellationTypeForIsb() .}
 */

public double getSatelliteInterSignalBiasNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets the GNSS measurement's satellite inter-signal bias uncertainty (1 sigma) in
 * nanoseconds with sub-nanosecond accuracy.
 *
 * <p>The value is only available if {@link #hasSatelliteInterSignalBiasUncertaintyNanos()} is
 * {@code true}.

 * @return Value is 0.0 or greater
 */

public double getSatelliteInterSignalBiasUncertaintyNanos() { throw new RuntimeException("Stub!"); }

/**
 * Gets the (post-correlation & integration) Signal-to-Noise ratio (SNR) in dB.
 *
 * <p>The value is only available if {@link #hasSnrInDb()} is {@code true}.
 */

public double getSnrInDb() { throw new RuntimeException("Stub!"); }

/**
 * Gets per-satellite-signal sync state.
 *
 * <p>It represents the current sync state for the associated satellite signal.
 *
 * <p>This value helps interpret {@link #getReceivedSvTimeNanos()}.

 * @return Value is either <code>0</code> or a combination of {@link android.location.GnssMeasurement#STATE_CODE_LOCK}, {@link android.location.GnssMeasurement#STATE_BIT_SYNC}, {@link android.location.GnssMeasurement#STATE_SUBFRAME_SYNC}, {@link android.location.GnssMeasurement#STATE_TOW_DECODED}, {@link android.location.GnssMeasurement#STATE_MSEC_AMBIGUOUS}, {@link android.location.GnssMeasurement#STATE_SYMBOL_SYNC}, {@link android.location.GnssMeasurement#STATE_GLO_STRING_SYNC}, {@link android.location.GnssMeasurement#STATE_GLO_TOD_DECODED}, {@link android.location.GnssMeasurement#STATE_BDS_D2_BIT_SYNC}, {@link android.location.GnssMeasurement#STATE_BDS_D2_SUBFRAME_SYNC}, {@link android.location.GnssMeasurement#STATE_GAL_E1BC_CODE_LOCK}, {@link android.location.GnssMeasurement#STATE_GAL_E1C_2ND_CODE_LOCK}, {@link android.location.GnssMeasurement#STATE_GAL_E1B_PAGE_SYNC}, {@link android.location.GnssMeasurement#STATE_SBAS_SYNC}, {@link android.location.GnssMeasurement#STATE_TOW_KNOWN}, {@link android.location.GnssMeasurement#STATE_GLO_TOD_KNOWN}, and {@link android.location.GnssMeasurement#STATE_2ND_CODE_LOCK}
 */

public int getState() { throw new RuntimeException("Stub!"); }

/**
 * Gets the satellite ID.
 *
 * <p>Interpretation depends on {@link #getConstellationType()}.
 * See {@link android.location.GnssStatus#getSvid(int) GnssStatus.getSvid(int)}.
 */

public int getSvid() { throw new RuntimeException("Stub!"); }

/**
 * Gets the time offset at which the measurement was taken in nanoseconds.
 *
 * <p>The reference receiver's time from which this is offset is specified by
 * {@link android.location.GnssClock#getTimeNanos() GnssClock.getTimeNanos()}.
 *
 * <p>The sign of this value is given by the following equation:
 * <pre>
 *      measurement time = TimeNanos + TimeOffsetNanos</pre>
 *
 * <p>The value provides an individual time-stamp for the measurement, and allows sub-nanosecond
 * accuracy.
 */

public double getTimeOffsetNanos() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getAutomaticGainControlLevelDb()} is available,
 * {@code false} otherwise.
 *
 * @deprecated Use {@link android.location.GnssMeasurementsEvent#getGnssAutomaticGainControls() GnssMeasurementsEvent.getGnssAutomaticGainControls()} instead.
 */

@Deprecated
public boolean hasAutomaticGainControlLevelDb() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getBasebandCn0DbHz()} is available, {@code false} otherwise.
 */

public boolean hasBasebandCn0DbHz() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getCarrierCycles()} is available, {@code false} otherwise.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeState()} instead.
 */

@Deprecated
public boolean hasCarrierCycles() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getCarrierFrequencyHz()} is available, {@code false}
 * otherwise.
 */

public boolean hasCarrierFrequencyHz() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getCarrierPhase()} is available, {@code false} otherwise.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeState()} instead.
 */

@Deprecated
public boolean hasCarrierPhase() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getCarrierPhaseUncertainty()} is available, {@code false}
 * otherwise.
 *
 * @deprecated use {@link #getAccumulatedDeltaRangeState()} instead.
 */

@Deprecated
public boolean hasCarrierPhaseUncertainty() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getCodeType()} is available,
 * {@code false} otherwise.
 */

public boolean hasCodeType() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getFullInterSignalBiasNanos()} is available,
 * {@code false} otherwise.
 */

public boolean hasFullInterSignalBiasNanos() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getFullInterSignalBiasUncertaintyNanos()} is available,
 * {@code false} otherwise.
 */

public boolean hasFullInterSignalBiasUncertaintyNanos() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getSatelliteInterSignalBiasNanos()} is available,
 * {@code false} otherwise.
 */

public boolean hasSatelliteInterSignalBiasNanos() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getSatelliteInterSignalBiasUncertaintyNanos()} is available,
 * {@code false} otherwise.
 */

public boolean hasSatelliteInterSignalBiasUncertaintyNanos() { throw new RuntimeException("Stub!"); }

/**
 * Returns {@code true} if {@link #getSnrInDb()} is available, {@code false} otherwise.
 */

public boolean hasSnrInDb() { throw new RuntimeException("Stub!"); }

public java.lang.String toString() { throw new RuntimeException("Stub!"); }

public void writeToParcel(android.os.Parcel parcel, int flags) { throw new RuntimeException("Stub!"); }

/**
 * The state of the {@link #getAccumulatedDeltaRangeMeters()} has a cycle slip detected.
 */

public static final int ADR_STATE_CYCLE_SLIP = 4; // 0x4

/**
 * Reports whether the flag {@link #ADR_STATE_HALF_CYCLE_RESOLVED} has been reported by the
 * GNSS hardware.
 *
 * <p> When this bit is set, the value of {@link #getAccumulatedDeltaRangeUncertaintyMeters()}
 * can be low (centimeter level) whether or not the half cycle ambiguity is resolved.
 *
 * <p> When this bit is unset, the value of {@link #getAccumulatedDeltaRangeUncertaintyMeters()}
 * is larger, to cover the potential error due to half cycle ambiguity being unresolved.
 */

public static final int ADR_STATE_HALF_CYCLE_REPORTED = 16; // 0x10

/**
 * Reports whether the value {@link #getAccumulatedDeltaRangeMeters()} has resolved the half
 * cycle ambiguity.
 *
 * <p> When this bit is set, the {@link #getAccumulatedDeltaRangeMeters()} corresponds to the
 * carrier phase measurement plus an accumulated integer number of carrier full cycles.
 *
 * <p> When this bit is unset, the {@link #getAccumulatedDeltaRangeMeters()} corresponds to the
 * carrier phase measurement plus an accumulated integer number of carrier half cycles.
 *
 * <p> For signals that have databits, the carrier phase tracking loops typically use a costas
 * loop discriminator.  This type of tracking loop introduces a half-cycle ambiguity that is
 * resolved by searching through the received data for known patterns of databits (e.g. GPS uses
 * the TLM word) which then determines the polarity of the incoming data and resolves the
 * half-cycle ambiguity.
 *
 * <p>Before the half-cycle ambiguity has been resolved it is possible that the ADR_STATE_VALID
 * flag is set:
 *
 * <ul>
 *   <li> In cases where ADR_STATE_HALF_CYCLE_REPORTED is not set, the
 *   ADR_STATE_HALF_CYCLE_RESOLVED flag will not be available. Here, a half wave length will be
 *   added to the returned accumulated delta range uncertainty to indicate the half cycle
 *   ambiguity.
 *   <li> In cases where ADR_STATE_HALF_CYCLE_REPORTED is set, half cycle ambiguity will be
 *   indicated via both the ADR_STATE_HALF_CYCLE_RESOLVED flag and as well a half wave length
 *   added to the returned accumulated delta range uncertainty.
 * </ul>
 */

public static final int ADR_STATE_HALF_CYCLE_RESOLVED = 8; // 0x8

/**
 * The state of the {@link #getAccumulatedDeltaRangeMeters()} has detected a reset.
 */

public static final int ADR_STATE_RESET = 2; // 0x2

/**
 * The state of the value {@link #getAccumulatedDeltaRangeMeters()} is invalid or unknown.
 */

public static final int ADR_STATE_UNKNOWN = 0; // 0x0

/**
 * The state of the {@link #getAccumulatedDeltaRangeMeters()} is valid.
 */

public static final int ADR_STATE_VALID = 1; // 0x1

@android.annotation.NonNull public static final android.os.Parcelable.Creator<android.location.GnssMeasurement> CREATOR;
static { CREATOR = null; }

/**
 * The measurement shows signs of multi-path.
 */

public static final int MULTIPATH_INDICATOR_DETECTED = 1; // 0x1

/**
 * The measurement shows no signs of multi-path.
 */

public static final int MULTIPATH_INDICATOR_NOT_DETECTED = 2; // 0x2

/**
 * The indicator is not available or the presence or absence of multipath is unknown.
 */

public static final int MULTIPATH_INDICATOR_UNKNOWN = 0; // 0x0

/** This GNSS measurement's tracking state has secondary code lock. */

public static final int STATE_2ND_CODE_LOCK = 65536; // 0x10000

/** This Beidou measurement's tracking state has D2 bit sync. */

public static final int STATE_BDS_D2_BIT_SYNC = 256; // 0x100

/** This Beidou measurement's tracking state has D2 sub-frame sync. */

public static final int STATE_BDS_D2_SUBFRAME_SYNC = 512; // 0x200

/** This GNSS measurement's tracking state has bit sync. */

public static final int STATE_BIT_SYNC = 2; // 0x2

/** This GNSS measurement's tracking state has code lock. */

public static final int STATE_CODE_LOCK = 1; // 0x1

/** This Galileo measurement's tracking state has E1B/C code lock. */

public static final int STATE_GAL_E1BC_CODE_LOCK = 1024; // 0x400

/** This Galileo measurement's tracking state has E1B page sync. */

public static final int STATE_GAL_E1B_PAGE_SYNC = 4096; // 0x1000

/** This Galileo measurement's tracking state has E1C secondary code lock. */

public static final int STATE_GAL_E1C_2ND_CODE_LOCK = 2048; // 0x800

/** This Glonass measurement's tracking state has string sync. */

public static final int STATE_GLO_STRING_SYNC = 64; // 0x40

/** This Glonass measurement's tracking state has time-of-day decoded. */

public static final int STATE_GLO_TOD_DECODED = 128; // 0x80

/**
 * This Glonass measurement's tracking state has time-of-day known, possibly not decoded
 * over the air but has been determined from other sources. If TOD decoded is set then TOD Known
 * will also be set.
 */

public static final int STATE_GLO_TOD_KNOWN = 32768; // 0x8000

/** This GNSS measurement's tracking state contains millisecond ambiguity. */

public static final int STATE_MSEC_AMBIGUOUS = 16; // 0x10

/** This SBAS measurement's tracking state has whole second level sync. */

public static final int STATE_SBAS_SYNC = 8192; // 0x2000

/** This GNSS measurement's tracking state has sub-frame sync. */

public static final int STATE_SUBFRAME_SYNC = 4; // 0x4

/** This GNSS measurement's tracking state has symbol sync. */

public static final int STATE_SYMBOL_SYNC = 32; // 0x20

/** This GNSS measurement's tracking state has time-of-week decoded. */

public static final int STATE_TOW_DECODED = 8; // 0x8

/**
 * This GNSS measurement's tracking state has time-of-week known, possibly not decoded
 * over the air but has been determined from other sources. If TOW decoded is set then TOW Known
 * will also be set.
 */

public static final int STATE_TOW_KNOWN = 16384; // 0x4000

/** This GNSS measurement's tracking state is invalid or unknown. */

public static final int STATE_UNKNOWN = 0; // 0x0
}

