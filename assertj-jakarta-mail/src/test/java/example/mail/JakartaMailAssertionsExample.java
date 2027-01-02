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
package example.mail;

// @formatter:off
// tag::imports[]
import static io.github.dan323.assertj.jakarta.mail.api.Assertions.assertThat;
import static io.github.dan323.assertj.jakarta.mail.api.InstanceOfAssertFactories.MESSAGE;
import static org.assertj.core.api.Assertions.assertThat;
// end::imports[]

import java.io.UnsupportedEncodingException;
import java.time.Instant;
import java.util.Date;

import org.junit.jupiter.api.Test;

import jakarta.mail.Flags;
import jakarta.mail.Message;
import jakarta.mail.Message.RecipientType;
import jakarta.mail.MessagingException;
import jakarta.mail.Part;
import jakarta.mail.Session;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeBodyPart;
import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.MimeMultipart;

class JakartaMailAssertionsExample {

  @Test
  void message() throws MessagingException {
    // tag::message[]
    Message message = new MimeMessage((Session) null);
    message.setSubject("Welcome");
    message.setFrom(new InternetAddress("noreply@example.com"));
    message.addRecipients(RecipientType.TO, InternetAddress.parse("Ada <ada@example.com>, grace@example.com"));
    message.setText("Hello Ada");

    assertThat(message).hasSubject("Welcome")
                       .hasFrom("noreply@example.com")
                       .hasRecipients(RecipientType.TO, "ada@example.com", "grace@example.com");

    assertThat(message).textContent().contains("Hello Ada");
    // end::message[]
  }

  @Test
  void addresses() throws MessagingException, UnsupportedEncodingException {
    // tag::addresses[]
    Message message = new MimeMessage((Session) null);
    message.setFrom(new InternetAddress("ada@example.com", "Ada"));
    message.addRecipients(RecipientType.TO, InternetAddress.parse("grace@example.com"));

    assertThat(message).hasTo("grace@example.com")
                       .hasReplyTo("ada@example.com");
    assertThat(message).from()
                       .containsOnlyAddresses("Ada@example.com")
                       .personals().containsExactly("Ada");
    assertThat(message).allRecipients().hasSize(1);
    assertThat(message).from()
                       .first()
                       .hasPersonal("Ada")
                       .email().endsWith("@example.com");
    // end::addresses[]
  }

  @Test
  void content() throws MessagingException {
    // tag::content[]
    MimeMessage message = new MimeMessage((Session) null);
    MimeBodyPart text = new MimeBodyPart();
    text.setText("Hello Ada");
    MimeBodyPart html = new MimeBodyPart();
    html.setText("<p>Hello Ada</p>", "utf-8", "html");
    message.setContent(new MimeMultipart("alternative", text, html));

    assertThat(message).hasContentType("multipart/alternative");
    assertThat(message).textContent().isEqualTo("Hello Ada");
    assertThat(message).htmlContent().contains("<p>");
    // end::content[]
  }

  @Test
  void attachments() throws MessagingException {
    // tag::attachments[]
    MimeMessage message = new MimeMessage((Session) null);
    MimeBodyPart report = new MimeBodyPart();
    report.setText("42");
    report.setDisposition(Part.ATTACHMENT);
    report.setFileName("report.txt");
    message.setContent(new MimeMultipart(report));

    assertThat(message).hasAttachment("report.txt");
    assertThat(message).attachmentNames().containsExactly("report.txt");
    assertThat(message).attachments()
                       .first()
                       .hasContentType("text/plain")
                       .fileName().endsWith(".txt");
    // end::attachments[]
  }

  @Test
  void nestedParts() throws MessagingException {
    // tag::nested[]
    MimeBodyPart text = new MimeBodyPart();
    text.setText("Hello Ada");
    MimeBodyPart html = new MimeBodyPart();
    html.setText("<p>Hello Ada</p>", "utf-8", "html");
    MimeBodyPart body = new MimeBodyPart();
    body.setContent(new MimeMultipart("alternative", text, html));
    MimeMessage message = new MimeMessage((Session) null);
    message.setContent(new MimeMultipart("mixed", body));

    assertThat(message).parts()
                       .first()
                       .hasContentType("multipart/alternative")
                       .htmlContent().contains("<p>");
    assertThat(message).parts()
                       .first()
                       .parts().hasSize(2)
                       .first()
                       .hasContentType("text/plain");
    // end::nested[]
  }

  @Test
  void headers() throws MessagingException {
    // tag::headers[]
    Message message = new MimeMessage((Session) null);
    message.setHeader("X-Priority", "1");
    message.setSentDate(new Date());
    message.setFlag(Flags.Flag.SEEN, true);

    assertThat(message).hasHeader("X-Priority", "1")
                       .doesNotHaveHeader("X-Campaign")
                       .hasFlag(Flags.Flag.SEEN)
                       .hasNoSubject();
    assertThat(message).sentDate().isBeforeOrEqualTo(Instant.now());
    // end::headers[]
  }

  @Test
  void factory() throws MessagingException {
    // tag::factory[]
    Object actual = new MimeMessage((Session) null);
    ((Message) actual).setSubject("Welcome");

    assertThat(actual).asInstanceOf(MESSAGE)
                      .hasSubject("Welcome");
    // end::factory[]
  }

}
// @formatter:on
