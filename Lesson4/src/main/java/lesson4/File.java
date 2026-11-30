//package lesson4;
//
//import java.util.Objects;
//
//public class File {
//    private final String name;
//    private final String extension;
//    private final long size;
//
//    public File(String name, String extension, long size) {
//        this.name = name;
//        this.extension = extension;
//        this.size = size;
//    }
//
//    public static void main(String[] args) {
//        File doc = new TextFile("report", "txt", 4096, "UTF-8", 2048);
//        File photo = new ImageFile("egg", "jpg", 2_500_000, 3840, 2160);
//        File results = new ArchiveFile("results", "zip", 500_000, 2_000_000);
//
//        File[] files = {doc, photo, results};
//
//        for (File file : files) {
//            System.out.println(file.getDescription());
//        }
//
//        File docCopy = new TextFile("report", "txt", 4096, "UTF-8", 2048);
//        System.out.println("toString(): " + photo);
//        System.out.println("doc.equals(docCopy): " + doc.equals(docCopy));
//        System.out.println("Хэш-коды совпадают: " + (doc.hashCode() == docCopy.hashCode()));
//    }
//
//    public String getName() {
//        return this.name;
//    }
//
//    public String getExtension() {
//        return this.extension;
//    }
//
//    public long getSize() {
//        return this.size;
//    }
//
//    public String getDescription() {
//        return String.format("Это файл '%s.%s', его размер %d Б.", name, extension, size);
//    }
//
//    @Override
//    public String toString() {
//        return "File{name='" + name + "', extension=" + extension + ", size=" + size + "}";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) {
//            return true;
//        }
//        if (o == null || this.getClass() != o.getClass()) {
//            return false;
//        }
//
//        File file = (File) o;
//        boolean isSameSize = (this.size == file.size);
//        boolean isSameName = Objects.equals(this.name, file.name);
//        boolean isSameExtension = Objects.equals(this.extension, file.extension);
//
//        return isSameSize && isSameName && isSameExtension;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(name, extension, size);
//    }
//}
//
//class TextFile extends File {
//    private final String encoding;
//    private final int characterCount;
//
//    public TextFile(String name, String extension, long size, String encoding, int characterCount) {
//        super(name, extension, size);
//        this.encoding = encoding;
//        this.characterCount = characterCount;
//    }
//
//    @Override
//    public String getDescription() {
//        return super.getDescription() + String.format(
//                " - Текстовый документ [кодировка: %s, количество символов: %d]", encoding, characterCount
//        );
//    }
//
//    @Override
//    public String toString() {
//        return "TextFile{name='" + getName() + "', extension=" + getExtension() + ", size=" + getSize() +
//                ", encoding=" + encoding + ", characterCount=" + characterCount + "}";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (!super.equals(o)) {
//            return false;
//        }
//        TextFile textFile = (TextFile) o;
//        return this.characterCount == textFile.characterCount && Objects.equals(this.encoding, textFile.encoding);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(super.hashCode(), encoding, characterCount);
//    }
//}
//
//class ImageFile extends File {
//    private final int width;
//    private final int height;
//
//    public ImageFile(String name, String extension, long size, int width, int height) {
//        super(name, extension, size);
//        this.width = width;
//        this.height = height;
//    }
//
//    public double getMegapixels() {
//        return (width * height) / 1000000.0;
//    }
//
//    @Override
//    public String getDescription() {
//        return super.getDescription() + String.format(
//                " — Изображение [%dx%d px, %.2f Мп]", width, height, getMegapixels()
//        );
//    }
//
//    @Override
//    public String toString() {
//        return "ImageFile{name='" + getName() + "', extension=" + getExtension() + ", size=" + getSize() +
//                ", width=" + width + ", height=" + height + "}";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (!super.equals(o)) return false;
//        ImageFile imageFile = (ImageFile) o;
//        return this.width == imageFile.width && this.height == imageFile.height;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(super.hashCode(), width, height);
//    }
//}
//
//class ArchiveFile extends File {
//    private final long uncompressedSize;
//
//    public ArchiveFile(String name, String extension, long size, long uncompressedSize) {
//        super(name, extension, size);
//        this.uncompressedSize = uncompressedSize;
//    }
//
//    public double getCompressionRatio() {
//        if (uncompressedSize == 0) {
//            return 0.0;
//        }
//        return (1.0 - (double) getSize() / uncompressedSize) * 100.0;
//    }
//
//    @Override
//    public String getDescription() {
//        return super.getDescription() + String.format(
//                " — Архив [исходный размер: %d байт, сжатие: %.1f%%]",
//                uncompressedSize, getCompressionRatio()
//        );
//    }
//
//    @Override
//    public String toString() {
//        return "ArchiveFile{name='" + getName() + "', extension=" + getExtension() + "', sizeInBytes=" + getSize() +
//                ", uncompressedSize=" + uncompressedSize + "}";
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (!super.equals(o)) return false;
//        ArchiveFile archiveFile = (ArchiveFile) o;
//        return uncompressedSize == archiveFile.uncompressedSize;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(super.hashCode(), uncompressedSize);
//    }
//}
