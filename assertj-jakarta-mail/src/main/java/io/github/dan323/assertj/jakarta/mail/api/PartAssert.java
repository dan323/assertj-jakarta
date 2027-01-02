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
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveContentType.shouldHaveContentType;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveFileName.shouldHaveFileName;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveHtmlContent.shouldHaveHtmlContent;
import static io.github.dan323.assertj.jakarta.mail.error.ShouldHaveTextContent.shouldHaveTextContent;
import static java.util.Objects.requireNonNull;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.assertj.core.api.AbstractAssert;
import org.assertj.core.api.AbstractStringAssert;

import jakarta.activation.MimeType;
import jakarta.activation.MimeTypeParseException;
import jakarta.mail.MessagingException;
import jakarta.mail.Multipart;
import jakarta.mail.Part;
import jakarta.mail.internet.MimeUtility;

/// Assertions for [Part], such as an attachment or another body part of a message.
///
/// Reading a part can fail: a [MessagingException] is then wrapped in an [IllegalStateException], and an [IOException]
/// in an [UncheckedIOException].
///
/// @author dan323
public class PartAssert extends AbstractAssert<PartAssert, Part> {

  /// Creates a new [PartAssert].
  ///
  /// @param actual the actual value to verify
  protected PartAssert(final Part actual) {
    super(actual, PartAssert.class);
  }

  /// Verifies that the actual [Part] has the given file name.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setFileName("report.pdf");
  ///
  /// // this assertion succeeds
  /// assertThat(part).hasFileName("report.pdf");
  ///
  /// // this assertion fails
  /// assertThat(part).hasFileName("invoice.pdf");
  /// ```
  ///
  /// @param expected the expected file name.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the expected file name is `null`.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] has another file name or none.
  public PartAssert hasFileName(String expected) {
    isNotNull();
    requireNonNull(expected, "The expected file name should not be null");
    String fileName = read(() -> fileNameOf(actual));
    if (!expected.equals(fileName)) {
      throw assertionError(shouldHaveFileName(actual, expected, fileName));
    }
    return myself;
  }

  /// Verifies that the actual [Part] has the given MIME type, ignoring parameters such as `charset`.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setText("Hello");
  ///
  /// // this assertion succeeds
  /// assertThat(part).hasContentType("text/plain");
  ///
  /// // this assertion fails
  /// assertThat(part).hasContentType("text/html");
  /// ```
  ///
  /// @param mimeType the expected type, such as `application/pdf` or `image/*`.
  /// @return `this` assertion object.
  /// @throws NullPointerException if the type is `null`.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] has another content type.
  public PartAssert hasContentType(String mimeType) {
    isNotNull();
    requireNonNull(mimeType, "The expected content type should not be null");
    String contentType = read(() -> actual.getDataHandler().getContentType());
    if (!hasType(contentType, mimeType)) {
      throw assertionError(shouldHaveContentType(actual, mimeType, contentType));
    }
    return myself;
  }

  /// Returns assertions on the file name.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setFileName("report.pdf");
  ///
  /// // this assertion succeeds
  /// assertThat(part).fileName().endsWith(".pdf");
  ///
  /// // this assertion fails
  /// assertThat(part).fileName().endsWith(".txt");
  /// ```
  ///
  /// @return a new assertion object for the file name.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] has no file name.
  public AbstractStringAssert<?> fileName() {
    isNotNull();
    String fileName = read(() -> fileNameOf(actual));
    if (fileName == null) {
      throw assertionError(shouldHaveFileName(actual));
    }
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(fileName));
  }

  /// Returns assertions on the content type, with its parameters.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setText("Hello", "utf-8");
  ///
  /// // this assertion succeeds
  /// assertThat(part).contentType().contains("charset=utf-8");
  ///
  /// // this assertion fails
  /// assertThat(part).contentType().startsWith("image/");
  /// ```
  ///
  /// @return a new assertion object for the content type.
  /// @throws AssertionError if the actual [Part] is `null`.
  public AbstractStringAssert<?> contentType() {
    isNotNull();
    String contentType = read(() -> actual.getDataHandler().getContentType());
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(contentType));
  }

  /// Returns assertions on the text content of the actual [Part]: the part itself if it is `text/plain`, or its first
  /// `text/plain` part, searching nested multiparts and skipping attachments.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setText("Hello Ada");
  ///
  /// // this assertion succeeds
  /// assertThat(part).textContent().contains("Ada");
  ///
  /// // this assertion fails
  /// assertThat(part).textContent().contains("Grace");
  /// ```
  ///
  /// @return a new assertion object for the text content.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] has no text content.
  public AbstractStringAssert<?> textContent() {
    isNotNull();
    String text = read(() -> findText(actual, "text/plain")).orElseThrow(() -> assertionError(shouldHaveTextContent(actual)));
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(text));
  }

  /// Returns assertions on the HTML content of the actual [Part]: the part itself if it is `text/html`, or its first
  /// `text/html` part, searching nested multiparts and skipping attachments.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setText("Hello Ada", "utf-8", "html");
  ///
  /// // this assertion succeeds
  /// assertThat(part).htmlContent().contains("Ada");
  ///
  /// // this assertion fails
  /// assertThat(part).htmlContent().contains("Grace");
  /// ```
  ///
  /// @return a new assertion object for the HTML content.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] has no HTML content.
  public AbstractStringAssert<?> htmlContent() {
    isNotNull();
    String html = read(() -> findText(actual, "text/html")).orElseThrow(() -> assertionError(shouldHaveHtmlContent(actual)));
    return withStateOf(info, org.assertj.core.api.Assertions.assertThat(html));
  }

  /// Returns assertions on the body parts of a multipart [Part], without the parts nested in them.
  ///
  /// Example:
  ///
  /// ```java
  /// MimeBodyPart text = new MimeBodyPart();
  /// text.setText("Hello");
  /// MimeBodyPart part = new MimeBodyPart();
  /// part.setContent(new MimeMultipart(text));
  ///
  /// // this assertion succeeds
  /// assertThat(part).parts().hasSize(1).first().textContent().isEqualTo("Hello");
  ///
  /// // this assertion fails
  /// assertThat(part).parts().isEmpty();
  /// ```
  ///
  /// @return a new assertion object.
  /// @throws AssertionError if the actual [Part] is `null`.
  /// @throws AssertionError if the actual [Part] is not a multipart one.
  public PartListAssert parts() {
    isNotNull();
    Optional<List<Part>> parts = read(() -> findBodyParts(actual));
    if (parts.isEmpty()) {
      String contentType = read(() -> actual.getDataHandler().getContentType());
      throw assertionError(shouldHaveContentType(actual, "multipart/*", contentType));
    }
    return withStateOf(info, new PartListAssert(parts.get()));
  }

  // the reading of parts, shared with MessageAssert

  static String fileNameOf(Part part) throws MessagingException, IOException {
    String fileName = part.getFileName();
    return fileName == null ? null : MimeUtility.decodeText(fileName);
  }

  static List<Part> bodyParts(Multipart multipart) throws MessagingException {
    List<Part> parts = new ArrayList<>();
    for (int i = 0; i < multipart.getCount(); i++) {
      parts.add(multipart.getBodyPart(i));
    }
    return parts;
  }

  /// The body parts of a multipart part, or nothing if the part is not one.
  static Optional<List<Part>> findBodyParts(Part part) throws MessagingException, IOException {
    if (hasType(part.getDataHandler().getContentType(), "multipart/*") && part.getContent() instanceof Multipart multipart) {
      return Optional.of(bodyParts(multipart));
    }
    return Optional.empty();
  }

  static Optional<String> findText(Part part, String mimeType) throws MessagingException, IOException {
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

  static boolean isAttachment(Part part) throws MessagingException {
    return Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition());
  }

  static List<Part> attachments(Part part) throws MessagingException, IOException {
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

  static boolean hasType(String contentType, String expected) {
    try {
      return new MimeType(contentType).match(expected);
    } catch (MimeTypeParseException e) {
      return false;
    }
  }

  static <T> T read(MailReader<T> reader) {
    try {
      return reader.read();
    } catch (MessagingException e) {
      throw new IllegalStateException("Could not read the mail", e);
    } catch (IOException e) {
      throw new UncheckedIOException("Could not read the mail", e);
    }
  }

  @FunctionalInterface
  interface MailReader<T> {
    T read() throws MessagingException, IOException;
  }

}
