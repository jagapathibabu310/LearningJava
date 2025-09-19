package Java8Features;

public class MapVSFlatMap
{
//    Both are intermediate methods that returns Stream as part of the output.
//    map() - used for transformation. It takes a stream as data input and transforms the data and
//              returns another stream as output. E.g.: One To One Mapping.
//              Eg: one customer has one email id, so in this case we go for map() method.
//              [a,b,c,d] -> [A,B,C,D]


//    flatmap() - used for transformation and flattering. It takes stream of a stream input, and it converts the
//                 stream of stream into a single stream and returns another stream as output.
//                 Eg: One To Many Mapping.
//                 Eg: one customer has one or more phone numbers, so in this case we go for flatmap().
//                 [[a,b], [c,d], [e,f]] -> [A,B,C,D,E,F]
}
