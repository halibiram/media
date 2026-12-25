/*
 * Copyright (C) 2016 The Android Open Source Project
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
 * limitations under the License.
 */
package androidx.media3.extractor.ts;

import static androidx.media3.extractor.ts.DefaultTsPayloadReaderFactory.parseDolbyVisionDescriptor;
import static com.google.common.truth.Truth.assertThat;

import org.junit.Test;

public final class DolbyVisionDescriptorTest {
  @Test
  public void singleTrackHevc_reportsProfileAndLevel() {
    assertThat(parseDolbyVisionDescriptor(new byte[] {5, 1, 9, (byte) 0xB0, 5, 1, 0, 14, 55, 96}))
        .isEqualTo("dvhe.07.06");
    assertThat(parseDolbyVisionDescriptor(new byte[] {(byte) 0xB0, 4, 1, 0, 16, 53}))
        .isEqualTo("dvhe.08.06");
  }

  @Test
  public void truncatedOrSeparateOrNonHevc_isNotAdvertisedAsDolbyVisionHevc() {
    assertThat(parseDolbyVisionDescriptor(new byte[] {(byte) 0xB0, 5, 1, 0, 14, 55})).isNull();
    assertThat(parseDolbyVisionDescriptor(new byte[] {(byte) 0xB0, 4, 1, 0, 14, 54})).isNull();
    assertThat(parseDolbyVisionDescriptor(new byte[] {(byte) 0xB0, 4, 1, 0, 14, 49})).isNull();
    assertThat(parseDolbyVisionDescriptor(new byte[] {(byte) 0xB0, 4, 1, 0, 20, 53})).isNull();
  }
}
