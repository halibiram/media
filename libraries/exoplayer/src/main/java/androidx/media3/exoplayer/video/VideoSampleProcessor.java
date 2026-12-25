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
package androidx.media3.exoplayer.video;

import androidx.media3.common.Format;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;

/**
 * Optional processing of clear access units before MediaCodec. Each renderer owns its processor.
 * The same format mapping is used for capability queries, codec selection and reconfiguration.
 */
@UnstableApi
public interface VideoSampleProcessor {
  /** Creates an independent processor for each primary or secondary video renderer. */
  interface Factory {
    VideoSampleProcessor create();
  }

  /** Returns the decoder format. Must be side-effect free, including during track selection. */
  Format getDecoderFormat(Format source);

  /**
   * Processes one complete, unencrypted codec input in place. HEVC is Annex B at this point.
   * The buffer is flipped and must not be retained. Return the new size, or a negative value if
   * the access unit cannot be represented in the requested decoder format.
   */
  int process(Format source, ByteBuffer data);
}
