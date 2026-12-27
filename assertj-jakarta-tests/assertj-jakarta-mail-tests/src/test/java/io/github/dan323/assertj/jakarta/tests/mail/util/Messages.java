/*
 * Copyright 2012-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.github.dan323.assertj.jakarta.tests.mail.util;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.Session;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

public class Messages {

  public static MimeMessage message() {
    return new MimeMessage((Session) null);
  }

  public static MimeBodyPart textPart(String text, String subtype) throws MessagingException {
    var part = new MimeBodyPart();
    part.setText(text, "utf-8", subtype);
    return part;
  }

  public static MimeBodyPart multipartPart(MimeBodyPart... parts) throws MessagingException {
    var part = new MimeBodyPart();
    part.setContent(multipart(parts));
    return part;
  }

  public static Multipart multipart(MimeBodyPart... parts) throws MessagingException {
    return new MimeMultipart(parts);
  }

  /// The message as a recipient reads it, parsed from what was sent.
  public static Message received(MimeMessage message) throws MessagingException, IOException {
    var bytes = new ByteArrayOutputStream();
    message.writeTo(bytes);
    return new MimeMessage((Session) null, new ByteArrayInputStream(bytes.toByteArray()));
  }

}
