

# lzh-1.8-crypt-spring-boot-starter

A Spring Boot-based encryption tool starter that encapsulates the AES and RSA encryption algorithms, simplifying encryption and decryption operations.

## Features

- **AES Encryption/Decryption**: Supports multiple AES algorithm modes (e.g., CBC, GCM, etc.).
- **RSA Key Generation, Encryption, Decryption, Signing, and Verification**: Provides flexible RSA operations.
- **Utility Class Encapsulation**: Offers `AESUtils` and `RSAUtils` utility classes to streamline usage.
- **Exception Handling**: Unified exception encapsulation for easier error tracking and handling.

## Module Structure

- **AES Encryption Related**
  - `AESKeyPair`: AES key management.
  - `AESAdvancedKeyPair`: Key management supporting more advanced AES modes.
  - `AESUtils`: Provides static methods for AES encryption/decryption.
  - `AesAlgorithmEnum`: Defines AES algorithm types.

- **RSA Encryption Related**
  - `RSAKeyPair`: Manages RSA public and private keys, and provides encryption, decryption, signing, and verification functions.
  - `RSAPrivateKeyPair`: Encapsulates RSA private key operations.
  - `RSAPublicKeyPair`: Encapsulates RSA public key operations.
  - `RSAUtils`: Provides static methods for RSA operations.
  - `RsaAlgorithmEnum`, `SignAlgorithmEnum`: Defines RSA and signing algorithm types.

- **Exception Handling**
  - `CryptException`: Base encryption exception class.
  - `AESException`, `RSAException`: Encapsulate exceptions specific to AES and RSA operations.
  - `ErrorCode`: Defines enumeration of error codes.

## Usage Instructions

### 1. Add Dependency

Include this project as a dependency in your Spring Boot project.

### 2. AES Encryption/Decryption Example

```java
// Generate AES key
String key = AESUtils.genericKey();

// Encrypt
String encrypted = AESUtils.encrypt(AesAlgorithmEnum.AES_128_CBC, "Hello, World!", key);

// Decrypt
String decrypted = AESUtils.decrypt(AesAlgorithmEnum.AES_128_CBC, encrypted, key);
```

### 3. RSA Key Generation and Encryption/Decryption Example

```java
// Generate RSA key pair
RSAKeyPair keyPair = RSAUtils.createRSAKeyPair();

// Encrypt with public key
String encrypted = RSAUtils.encrypt(keyPair, "Secret Data");

// Decrypt with private key
String decrypted = RSAUtils.decrypt(keyPair, encrypted);
```

### 4. Signing and Verification

```java
// Sign
String signature = RSAUtils.sign(keyPair, "Data to sign");

// Verify
boolean isValid = RSAUtils.verify(keyPair, "Data to sign", signature);
```

## Exception Handling

All encryption operations throw `CryptException` or its subclasses (e.g., `AESException`, `RSAException`), allowing you to capture and handle exception messages.

## License

This project is licensed under the MIT License. Please refer to the [LICENSE](LICENSE) file for details.