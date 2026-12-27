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
package io.github.dan323.assertj.jakarta.mail.api;

import static io.github.dan323.assertj.jakarta.mail.api.AssertionStates.withStateOf;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveAttachment.shouldHaveAttachment;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveContentType.shouldHaveContentType;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFlag.shouldHaveFlag;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFrom.shouldHaveFrom;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHeader.shouldHaveHeader;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHtmlContent.shouldHaveHtmlContent;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveNoAttachments.shouldHaveNoAttachments;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveNoSubject.shouldHaveNoSubject;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveRecipients.shouldHaveRecipients;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveReplyTo.shouldHaveReplyTo;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveSender.shouldHaveSender;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveSentDate.shouldHaveSentDate;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveSubject.shouldHaveSubject;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveTextContent.shouldHaveTextContent;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldNotHaveHeader.shouldNotHaveHeader;
import static java.util.Objects.requireNonNull;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractInstantAssert;
import org.assertj.core.api.AbstractStringAssert;
import org.assertj.core.api.ListAssert;

import jakarta.activation.MimeType;
import jakarta.activation.MimeTypeParseException;
import jakarta.mail.Address;
import jakarta.mail.Flags;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.Part;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeUtility;

/// Assertions for [Message].
///
/// Addresses are compared by their email address only, ignoring the case and the display name, so that
/// `Ada <ada@example.com>` matches `ada@example.com`.
///
/// Reading a message can fail: a [MessagingException] is then wrapped in an [IllegalStateException], and an [IOException]
/// in an [UncheckedIOException].
///
/// @author dan323
public class MessageAssert extends AbstractAssert<MessageAssert, Message> {

  /// Creates a new [MessageAssert].
  ///
  /// @param actual the actual value to verify
  protected MessageAssert(final Message actual) {
    super(actual, MessageAssert.class);
  }

  /// Verifies that the actual [Message] has the given subject.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setSubject("Welcome");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasSubject("Welcome");
  ///
  /// // this assertion fails
  /// assertThat(message).hasSubject("Goodbye");
  /// ```
  ///
  /// @param expected the expected subject.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected subject is `null`.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] does not have the given subject.
  public MessageAssert hasSubject(String expected) {
    isNotNull();
    requireNonNull(expected, "The expected subject should not be null");
    String subject = read(actual::getSubject);
    if (!expected.equals(subject)) {
      throw assertionError(shouldHaveSubject(actual, expected, subject));
    }
    return myself;
  }

  /// Verifies that the actual [Message] is from exactly the given email addresses, in any order.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com", "Ada"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasFrom("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasFrom("grace@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] is not from exactly the given addresses.
  public MessageAssert hasFrom(String... addresses) {
    isNotNull();
    List<String> expected = AddressesAssert.validated(addresses);
    List<String> from = AddressesAssert.emails(read(actual::getFrom));
    if (!AddressesAssert.sameAddresses(from, expected)) {
      throw assertionError(shouldHaveFrom(actual, expected, from));
    }
    return myself;
  }

  /// Verifies that the recipients of the given type of the actual [Message] are exactly the given email addresses, in any
  /// order.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com, grace@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasRecipients(Message.RecipientType.TO, "grace@example.com", "ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasRecipients(Message.RecipientType.TO, "ada@example.com");
  /// ```
  ///
  /// @param type the type of the recipients, such as `TO`.
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the type or an address is `null`.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the recipients of that type are not exactly the given addresses.
  public MessageAssert hasRecipients(Message.RecipientType type, String... addresses) {
    isNotNull();
    requireNonNull(type, "The recipient type should not be null");
    List<String> expected = AddressesAssert.validated(addresses);
    List<String> recipients = AddressesAssert.emails(read(() -> actual.getRecipients(type)));
    if (!AddressesAssert.sameAddresses(recipients, expected)) {
      throw assertionError(shouldHaveRecipients(actual, type, expected, recipients));
    }
    return myself;
  }

  /// Returns assertions on the text content of the actual [Message].
  ///
  /// The text content is the first `text/plain` part of the message, searching nested multiparts and skipping
  /// attachments.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setText("Hello Ada");
  ///
  /// // this assertion succeeds
  /// assertThat(message).textContent().contains("Ada");
  ///
  /// // this assertion fails
  /// assertThat(message).textContent().contains("Grace");
  /// ```
  ///
  /// @return a new assertion object for the text content.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has no text content.
  public AbstractStringAssert<?> textContent() {
    isNotNull();
    String text = read(() -> findText(actual, "text/plain")).orElseThrow(() -> assertionError(shouldHaveTextContent(actual)));
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(text));
  }

  /// Verifies that the actual [Message] has no subject.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// // no subject
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasNoSubject();
  ///
  /// // this assertion fails
  /// assertThat(message).hasSubject("Welcome");
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has a subject.
  public MessageAssert hasNoSubject() {
    isNotNull();
    String subject = read(actual::getSubject);
    if (subject != null) {
      throw assertionError(shouldHaveNoSubject(actual, subject));
    }
    return myself;
  }

  /// Returns assertions on the subject of the actual [Message].
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setSubject("Welcome");
  ///
  /// // this assertion succeeds
  /// assertThat(message).subject().startsWith("Wel");
  ///
  /// // this assertion fails
  /// assertThat(message).subject().isBlank();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has no subject.
  public AbstractStringAssert<?> subject() {
    isNotNull();
    String subject = read(actual::getSubject);
    if (subject == null) {
      throw assertionError(shouldHaveSubject(actual));
    }
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(subject));
  }

  /// Verifies that the `Sender` header of the actual [Message] has the given email address, ignoring the case.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setHeader("Sender", "ada@example.com");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasSender("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasSender("grace@example.com");
  /// ```
  ///
  /// @param address the expected email address.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the address is `null`.
  /// @throws AssertionError if the sender is another one or there is none.
  public MessageAssert hasSender(String address) {
    isNotNull();
    requireNonNull(address, "The expected address should not be null");
    String sender = read(() -> {
      String[] values = actual.getHeader("Sender");
      return values == null ? null : AddressesAssert.email(InternetAddress.parseHeader(values[0], false)[0]);
    });
    if (sender == null || !AddressesAssert.normalized(sender).equals(AddressesAssert.normalized(address))) {
      throw assertionError(shouldHaveSender(actual, address, sender));
    }
    return myself;
  }

  /// Verifies that the replies to the actual [Message] go to exactly the given email addresses, in any order.
  /// A message without a `Reply-To` header is replied to its authors.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setReplyTo(InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasReplyTo("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasReplyTo("grace@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the replies do not go to exactly the given addresses.
  public MessageAssert hasReplyTo(String... addresses) {
    isNotNull();
    List<String> expected = AddressesAssert.validated(addresses);
    List<String> found = AddressesAssert.emails(read(actual::getReplyTo));
    if (!AddressesAssert.sameAddresses(found, expected)) {
      throw assertionError(shouldHaveReplyTo(actual, expected, found));
    }
    return myself;
  }

  /// Verifies that the `TO` recipients are exactly the given email addresses, in any order.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasTo("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasTo("grace@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the `TO` recipients are not exactly the given addresses.
  public MessageAssert hasTo(String... addresses) {
    return hasRecipients(Message.RecipientType.TO, addresses);
  }

  /// Verifies that the `CC` recipients are exactly the given email addresses, in any order.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.CC, InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasCc("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasCc("grace@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the `CC` recipients are not exactly the given addresses.
  public MessageAssert hasCc(String... addresses) {
    return hasRecipients(Message.RecipientType.CC, addresses);
  }

  /// Verifies that the `BCC` recipients are exactly the given email addresses, in any order.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.BCC, InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasBcc("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).hasBcc("grace@example.com");
  /// ```
  ///
  /// @param addresses the expected email addresses, without display names.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if an address is `null`.
  /// @throws AssertionError if the `BCC` recipients are not exactly the given addresses.
  public MessageAssert hasBcc(String... addresses) {
    return hasRecipients(Message.RecipientType.BCC, addresses);
  }

  /// Returns assertions on the authors of the actual [Message].
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).from().hasSize(1);
  ///
  /// // this assertion fails
  /// assertThat(message).from().isEmpty();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  public AddressesAssert from() {
    isNotNull();
    Address[] addresses = read(actual::getFrom);
    return withStateOf(info, new AddressesAssert(addresses == null ? new Address[0] : addresses));
  }

  /// Returns assertions on the recipients of the given type.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).recipients(Message.RecipientType.TO).hasSize(1);
  ///
  /// // this assertion fails
  /// assertThat(message).recipients(Message.RecipientType.CC).isNotEmpty();
  /// ```
  ///
  /// @param type the type of the recipients, such as `TO`.
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the type is `null`.
  public AddressesAssert recipients(Message.RecipientType type) {
    isNotNull();
    requireNonNull(type, "The recipient type should not be null");
    Address[] addresses = read(() -> actual.getRecipients(type));
    return withStateOf(info, new AddressesAssert(addresses == null ? new Address[0] : addresses));
  }

  /// Returns assertions on the recipients of all types.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.addRecipients(Message.RecipientType.TO, InternetAddress.parse("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).allRecipients().containsAddresses("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).allRecipients().isEmpty();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  public AddressesAssert allRecipients() {
    isNotNull();
    Address[] addresses = read(actual::getAllRecipients);
    return withStateOf(info, new AddressesAssert(addresses == null ? new Address[0] : addresses));
  }

  /// Returns assertions on the addresses the replies go to, which are the authors without a `Reply-To` header.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFrom(new InternetAddress("ada@example.com"));
  ///
  /// // this assertion succeeds
  /// assertThat(message).replyTo().containsOnlyAddresses("ada@example.com");
  ///
  /// // this assertion fails
  /// assertThat(message).replyTo().isEmpty();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  public AddressesAssert replyTo() {
    isNotNull();
    Address[] addresses = read(actual::getReplyTo);
    return withStateOf(info, new AddressesAssert(addresses == null ? new Address[0] : addresses));
  }

  /// Verifies that the actual [Message] has the given MIME type, ignoring parameters such as `charset`.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setText("Hello");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasContentType("text/plain");
  ///
  /// // this assertion fails
  /// assertThat(message).hasContentType("multipart/*");
  /// ```
  ///
  /// @param mimeType the expected type, such as `text/html` or `multipart/*`.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the type is `null`.
  /// @throws AssertionError if the actual [Message] has another content type.
  public MessageAssert hasContentType(String mimeType) {
    isNotNull();
    requireNonNull(mimeType, "The expected content type should not be null");
    String contentType = read(() -> actual.getDataHandler().getContentType());
    if (!hasType(contentType, mimeType)) {
      throw assertionError(shouldHaveContentType(actual, mimeType, contentType));
    }
    return myself;
  }

  /// Returns assertions on the HTML content of the actual [Message]: its first `text/html` part, searching nested multiparts and
  /// skipping attachments.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setText("Hello", "utf-8", "html");
  ///
  /// // this assertion succeeds
  /// assertThat(message).htmlContent().contains("Hello");
  ///
  /// // this assertion fails
  /// assertThat(message).htmlContent().contains("Bye");
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has no HTML content.
  public AbstractStringAssert<?> htmlContent() {
    isNotNull();
    String html = read(() -> findText(actual, "text/html")).orElseThrow(() -> assertionError(shouldHaveHtmlContent(actual)));
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(html));
  }

  /// Verifies that the actual [Message] has an attachment with the given file name, searching nested multiparts.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// var part = new MimeBodyPart();
  /// part.attachFile("report.pdf");
  /// message.setContent(new MimeMultipart(part));
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasAttachment("report.pdf");
  ///
  /// // this assertion fails
  /// assertThat(message).hasAttachment("invoice.pdf");
  /// ```
  ///
  /// @param fileName the expected file name.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the file name is `null`.
  /// @throws AssertionError if there is no such attachment.
  public MessageAssert hasAttachment(String fileName) {
    isNotNull();
    requireNonNull(fileName, "The expected file name should not be null");
    List<String> names = names(read(() -> attachments(actual)));
    if (!names.contains(fileName)) {
      throw assertionError(shouldHaveAttachment(actual, fileName, names));
    }
    return myself;
  }

  /// Verifies that the actual [Message] has no attachments.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setText("Hello");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasNoAttachments();
  ///
  /// // this assertion fails
  /// assertThat(message).hasAttachment("report.pdf");
  /// ```
  ///
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has an attachment.
  public MessageAssert hasNoAttachments() {
    isNotNull();
    List<Part> attachments = read(() -> attachments(actual));
    if (!attachments.isEmpty()) {
      throw assertionError(shouldHaveNoAttachments(actual, names(attachments)));
    }
    return myself;
  }

  /// Returns assertions on the file names of the attachments which have one.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// var part = new MimeBodyPart();
  /// part.attachFile("report.pdf");
  /// message.setContent(new MimeMultipart(part));
  ///
  /// // this assertion succeeds
  /// assertThat(message).attachmentNames().containsExactly("report.pdf");
  ///
  /// // this assertion fails
  /// assertThat(message).attachmentNames().isEmpty();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  public ListAssert<String> attachmentNames() {
    isNotNull();
    List<String> names = new ArrayList<>(names(read(() -> attachments(actual))));
    return withStateOf(info, new ListAssert<>(names));
  }

  /// Verifies that the actual [Message] has the given header.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setHeader("X-Priority", "1");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasHeader("x-priority");
  ///
  /// // this assertion fails
  /// assertThat(message).hasHeader("X-Campaign");
  /// ```
  ///
  /// @param name the name of the header, whatever its case.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the name is `null`.
  /// @throws AssertionError if there is no such header.
  public MessageAssert hasHeader(String name) {
    isNotNull();
    requireNonNull(name, "The header name should not be null");
    if (headerValues(name).isEmpty()) {
      throw assertionError(shouldHaveHeader(actual, name));
    }
    return myself;
  }

  /// Verifies that the actual [Message] has a header with the given value among its values.
  /// Values are compared decoded and unfolded.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setHeader("X-Priority", "1");
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasHeader("X-Priority", "1");
  ///
  /// // this assertion fails
  /// assertThat(message).hasHeader("X-Priority", "5");
  /// ```
  ///
  /// @param name the name of the header, whatever its case.
  /// @param value the expected value.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the name or the value is `null`.
  /// @throws AssertionError if the header does not have that value.
  public MessageAssert hasHeader(String name, String value) {
    isNotNull();
    requireNonNull(name, "The header name should not be null");
    requireNonNull(value, "The expected header value should not be null");
    List<String> values = headerValues(name);
    if (!values.contains(value)) {
      throw assertionError(shouldHaveHeader(actual, name, value, values));
    }
    return myself;
  }

  /// Verifies that the actual [Message] does not have the given header.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setHeader("X-Priority", "1");
  ///
  /// // this assertion succeeds
  /// assertThat(message).doesNotHaveHeader("X-Campaign");
  ///
  /// // this assertion fails
  /// assertThat(message).doesNotHaveHeader("X-Priority");
  /// ```
  ///
  /// @param name the name of the header, whatever its case.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the name is `null`.
  /// @throws AssertionError if there is such a header.
  public MessageAssert doesNotHaveHeader(String name) {
    isNotNull();
    requireNonNull(name, "The header name should not be null");
    List<String> values = headerValues(name);
    if (!values.isEmpty()) {
      throw assertionError(shouldNotHaveHeader(actual, name, values));
    }
    return myself;
  }

  /// Returns assertions on the values of the given header, decoded and unfolded.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setHeader("X-Priority", "1");
  ///
  /// // this assertion succeeds
  /// assertThat(message).header("X-Priority").containsExactly("1");
  ///
  /// // this assertion fails
  /// assertThat(message).header("X-Campaign");
  /// ```
  ///
  /// @param name the name of the header, whatever its case.
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the name is `null`.
  /// @throws AssertionError if there is no such header.
  public ListAssert<String> header(String name) {
    isNotNull();
    requireNonNull(name, "The header name should not be null");
    List<String> values = new ArrayList<>(headerValues(name));
    if (values.isEmpty()) {
      throw assertionError(shouldHaveHeader(actual, name));
    }
    return withStateOf(info, new ListAssert<>(values));
  }

  /// Returns assertions on the date the actual [Message] was sent.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setSentDate(new Date());
  ///
  /// // this assertion succeeds
  /// assertThat(message).sentDate().isBeforeOrEqualTo(Instant.now());
  ///
  /// // this assertion fails
  /// assertThat(message).sentDate().isAfter(Instant.now());
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws AssertionError if the actual [Message] has no sent date.
  public AbstractInstantAssert<?> sentDate() {
    isNotNull();
    Date date = read(actual::getSentDate);
    if (date == null) {
      throw assertionError(shouldHaveSentDate(actual));
    }
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(date.toInstant()));
  }

  /// Verifies that the actual [Message] has the given system flag.
  ///
  /// Example:
  ///
  /// ```java
  /// Message message = new MimeMessage(session);
  /// message.setFlag(Flags.Flag.SEEN, true);
  ///
  /// // this assertion succeeds
  /// assertThat(message).hasFlag(Flags.Flag.SEEN);
  ///
  /// // this assertion fails
  /// assertThat(message).hasFlag(Flags.Flag.ANSWERED);
  /// ```
  ///
  /// @param flag the expected flag, such as `SEEN`.
  /// @return `this` assertion object.
  /// @throws AssertionError if the actual [Message] is `null`.
  /// @throws NullPointerException if the flag is `null`.
  /// @throws AssertionError if the flag is not set.
  public MessageAssert hasFlag(Flags.Flag flag) {
    isNotNull();
    requireNonNull(flag, "The expected flag should not be null");
    if (!read(() -> actual.isSet(flag))) {
      throw assertionError(shouldHaveFlag(actual, flag));
    }
    return myself;
  }

  private static Optional<String> findText(Part part, String mimeType) throws MessagingException, IOException {
    // the Content-Type header of a message being written is only set when it is saved, unlike the type of its data
    String type = part.getDataHandler().getContentType();
    if (hasType(type, "multipart/*") && part.getContent() instanceof Multipart multipart) {
      for (int i = 0; i < multipart.getCount(); i++) {
        Part child = multipart.getBodyPart(i);
        if (!isAttachment(child)) {
          Optional<String> text = findText(child, mimeType);
          if (text.isPresent()) {
            return text;
          }
        }
      }
    } else if (hasType(type, mimeType) && part.getContent() instanceof String text) {
      return Optional.of(text);
    }
    return Optional.empty();
  }

  private static boolean isAttachment(Part part) throws MessagingException {
    return Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition());
  }

  private static List<Part> attachments(Part part) throws MessagingException, IOException {
    if (isAttachment(part)) {
      return List.of(part);
    }
    List<Part> attachments = new ArrayList<>();
    if (hasType(part.getDataHandler().getContentType(), "multipart/*") && part.getContent() instanceof Multipart multipart) {
      for (int i = 0; i < multipart.getCount(); i++) {
        attachments.addAll(attachments(multipart.getBodyPart(i)));
      }
    }
    return attachments;
  }

  private List<String> names(List<Part> parts) {
    return parts.stream()
                .map(part -> read(() -> part.getFileName() == null ? null : MimeUtility.decodeText(part.getFileName())))
                .filter(Objects::nonNull)
                .toList();
  }

  private List<String> headerValues(String name) {
    return read(() -> {
      String[] values = actual.getHeader(name);
      List<String> decoded = new ArrayList<>();
      if (values != null) {
        for (String value : values) {
          decoded.add(MimeUtility.decodeText(MimeUtility.unfold(value)));
        }
      }
      return decoded;
    });
  }

  private static boolean hasType(String contentType, String expected) {
    try {
      return new MimeType(contentType).match(expected);
    } catch (MimeTypeParseException e) {
      return false;
    }
  }

  private static <T> T read(MessageReader<T> reader) {
    try {
      return reader.read();
    } catch (MessagingException e) {
      throw new IllegalStateException("Could not read the message", e);
    } catch (IOException e) {
      throw new UncheckedIOException("Could not read the message", e);
    }
  }

  @FunctionalInterface
  private interface MessageReader<T> {
    T read() throws MessagingException, IOException;
  }

}
